import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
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
    const langues = this.soumissionForm.get('languesSouhaitees')?.value || [];
    if (event.target.checked) {
      if (!langues.includes(id)) langues.push(id);
    } else {
      const index = langues.indexOf(id);
      if (index > -1) langues.splice(index, 1);
    }
    this.soumissionForm.patchValue({ languesSouhaitees: langues });
  }

  onSubmit() {
    if (this.soumissionForm.invalid) {
      alert('Veuillez remplir tous les champs obligatoires.');
      return;
    }

    this.isSubmitting = true;
    const formData = this.soumissionForm.value;
    
    // ⚠️ METTEZ L'ID DE VOTRE UTILISATEUR ICI
    const professionnelId = 1; 
    
    const url = `http://localhost:8080/api/pro/soumissions?professionnelId=${professionnelId}`;

    // Construction du payload exact attendu par Spring Boot
    const payload = {
      resume: formData.resume,
      informationDetaillee: formData.informationDetaillee,
      domaine: { id: Number(formData.domaineId) },
      zonesVisees: [{ id: Number(formData.zoneId) }],
      languesSouhaitees: formData.languesSouhaitees.map((id: number) => ({ id: id }))
    };

    console.log('Envoi au backend:', payload);

    this.http.post(url, payload).subscribe({
      next: (res) => {
        this.isSubmitting = false;
        this.successMessage = 'Votre soumission a bien été reçue ! Nos équipes vont la traiter.';
        this.soumissionForm.reset();
        this.currentStep = 1;
      },
      error: (err) => {
        this.isSubmitting = false;
        console.error(err);
        this.errorMessage = 'Erreur: ' + (err.error?.message || 'Une erreur est survenue.');
      }
    });
  }
}