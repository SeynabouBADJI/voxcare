import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-questions-admin',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './questions-admin.component.html',
  styleUrls: ['./questions-admin.component.scss']
})
export class QuestionsAdminComponent implements OnInit {
  questions: any[] = [];
  loading = true;

  // Gestion du modal
  questionSelectionnee: any = null;
  mode: 'lecture' | 'modification' | 'reponse' = 'lecture';

  reponseForm: FormGroup;
  modificationForm: FormGroup;

  private apiUrl = 'http://localhost:8080/api/admin/questions';

  constructor(private http: HttpClient, private fb: FormBuilder) {
    this.reponseForm = this.fb.group({
      reponse: ['', Validators.required]
    });
    this.modificationForm = this.fb.group({
      contenu: ['', Validators.required]
    });
  }

  ngOnInit(): void {
    this.chargerQuestions();
  }

  chargerQuestions() {
    this.loading = true;
    this.http.get<any[]>(this.apiUrl).subscribe({
      next: (data) => {
        this.questions = data;
        this.loading = false;
      },
      error: (err) => {
        console.error(err);
        this.loading = false;
      }
    });
  }

  // --- OUVERTURE DES MODALS ---

  ouvrirLecture(q: any) {
    this.questionSelectionnee = q;
    this.mode = 'lecture';
  }

  ouvrirModalReponse(q: any) {
    this.questionSelectionnee = q;
    this.mode = 'reponse';
    this.reponseForm.reset();
  }

  ouvrirModalModification(q: any) {
    this.questionSelectionnee = q;
    this.mode = 'modification';
    this.modificationForm.patchValue({ contenu: q.contenu });
  }

  fermerModal() {
    this.questionSelectionnee = null;
    this.mode = 'lecture';
  }

  // --- ACTIONS ---

  envoyerReponse() {
    if (this.reponseForm.invalid) return;

    const payload = { reponse: this.reponseForm.value.reponse };
    this.http.put(`${this.apiUrl}/${this.questionSelectionnee.id}/repondre`, payload).subscribe({
      next: () => {
        alert('Réponse envoyée avec succès !');
        this.fermerModal();
        this.chargerQuestions();
      },
      error: (err) => console.error(err)
    });
  }

  sauvegarderModification() {
    if (this.modificationForm.invalid) return;

    const payload = { contenu: this.modificationForm.value.contenu };
    this.http.put(`${this.apiUrl}/${this.questionSelectionnee.id}`, payload).subscribe({
      next: () => {
        alert('Question modifiée avec succès !');
        this.fermerModal();
        this.chargerQuestions();
      },
      error: (err) => console.error(err)
    });
  }

  supprimerQuestion(id: number) {
    if (confirm('Voulez-vous vraiment supprimer cette question ? Cette action est irréversible.')) {
      this.http.delete(`${this.apiUrl}/${id}`).subscribe({
        next: () => {
          alert('Question supprimée.');
          this.chargerQuestions();
        },
        error: (err) => console.error(err)
      });
    }
  }
}