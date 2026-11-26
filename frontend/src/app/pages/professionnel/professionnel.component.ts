import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { DataService, Domaine, Langue, Zone } from '../../core/services/data.service';

@Component({
  selector: 'app-professionnel',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './professionnel.component.html',
  styleUrl: './professionnel.component.scss'
})
export class ProfessionnelComponent implements OnInit {
  currentStep: number = 1;
  soumissionForm: FormGroup;
  isSubmitting = false;
  successMessage = '';
  errorMessage = '';

  // Listes venant du backend
  domaines: Domaine[] = [];
  langues: Langue[] = [];
  zones: Zone[] = [];

  constructor(
    private fb: FormBuilder, 
    private http: HttpClient,
    private dataService: DataService
  ) {
    this.soumissionForm = this.fb.group({
      typeStructure: ['', Validators.required],
      nom: ['', Validators.required],
      prenom: ['', Validators.required],
      email: ['', [Validators.required, Validators.email]],
      telephone: ['', Validators.required],
      nomStructure: ['', Validators.required],
      ninea: [''],
      consortium: [''],
      domaineId: ['', Validators.required],
      zoneId: ['', Validators.required],
      languesSouhaitees: [[], Validators.required],
      titre: ['', Validators.required], 
      resume: ['', Validators.required],
      informationDetaillee: ['', Validators.required]
    });
  }

  ngOnInit(): void {
    // Charger les données depuis la base
    this.dataService.getDomaines().subscribe(data => this.domaines = data);
    this.dataService.getLangues().subscribe(data => this.langues = data);
    this.dataService.getZones().subscribe(data => this.zones = data);
  }

  nextStep() {
    if (this.currentStep === 1 && this.soumissionForm.get('typeStructure')?.invalid) {
       alert('Veuillez remplir les champs obligatoires.');
       return;
    }
    if (this.currentStep < 3) this.currentStep++;
  }

  prevStep() {
    if (this.currentStep > 1) this.currentStep--;
  }

  toggleLangue(id: number, event: any) {
    const languesActuelles = this.soumissionForm.get('languesSouhaitees')?.value || [];
    let nouvellesLangues = [...languesActuelles];

    if (event.target.checked) {
      if (!nouvellesLangues.includes(id)) nouvellesLangues.push(id);
    } else {
      nouvellesLangues = nouvellesLangues.filter((l: number) => l !== id);
    }
    
    this.soumissionForm.patchValue({ languesSouhaitees: nouvellesLangues });
  }

  onSubmit() {
    if (this.soumissionForm.invalid) {
      alert('Veuillez remplir tous les champs obligatoires.');
      return;
    }

    // 1. Récupération du token et de l'ID de l'utilisateur
    const token = localStorage.getItem('token');
    const professionnelId = localStorage.getItem('userId');

    // Sécurité : Si l'utilisateur n'est pas connecté, on bloque l'envoi
    if (!token || !professionnelId) {
      this.errorMessage = "Vous devez être connecté pour envoyer une soumission.";
      return;
    }

    this.isSubmitting = true;
    const formData = this.soumissionForm.value;
    
    // 2. Construction de l'URL avec le vrai ID
    const url = `http://localhost:8080/api/pro/soumissions?professionnelId=${professionnelId}`;

    // 3. Construction du payload
    const payload = {
      titre: formData.titre, 
      resume: formData.resume,
      informationDetaillee: formData.informationDetaillee,
      domaine: { id: Number(formData.domaineId) },
      zonesVisees: [{ id: Number(formData.zoneId) }],
      languesSouhaitees: formData.languesSouhaitees.map((id: number) => ({ id: id }))
    };

    // 4. Ajout du token dans les Headers de la requête
    const headers = new HttpHeaders({
      'Authorization': `Bearer ${token}`
    });

    console.log('Envoi au backend avec Token:', payload);

    // 5. Appel HTTP avec les headers
    this.http.post(url, payload, { headers }).subscribe({
      next: (res) => {
        this.isSubmitting = false;
        this.successMessage = 'Votre soumission a bien été reçue ! Nos équipes vont la traiter.';
        this.soumissionForm.reset();
        this.currentStep = 1;
      },
      error: (err) => {
        this.isSubmitting = false;
        console.error('Erreur:', err);
        this.errorMessage = 'Erreur: ' + (err.error?.message || 'Une erreur est survenue lors de l\'envoi.');
      }
    });
  }
}