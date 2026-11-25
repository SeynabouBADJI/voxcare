import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-poser-question',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './poser-question.component.html',
  styleUrl: './poser-question.component.scss'
})
export class PoserQuestionComponent {
  questionForm: FormGroup;
  successMessage = '';
  errorMessage = '';
  isSubmitting = false;

  constructor(private fb: FormBuilder, private http: HttpClient) {
    this.questionForm = this.fb.group({
      contenu: ['', Validators.required],
      langue: { id: 1 } // ID 1 = Wolof par défaut
    });
  }

  onSubmit() {
    if (this.questionForm.invalid) return;

    this.isSubmitting = true;
    this.successMessage = '';
    this.errorMessage = '';

    const payload = this.questionForm.value;
    
    // ⚠️ On récupère l'ID de l'utilisateur connecté depuis le localStorage
    // (En attendant le vrai JWT, on met '1' par défaut si non trouvé)
    const userId = localStorage.getItem('userId') || '1'; 

    this.http.post(`http://localhost:8080/api/public/questions?userId=${userId}`, payload).subscribe({
      next: (res) => {
        this.isSubmitting = false;
        this.successMessage = 'Votre question a bien été envoyée. Nos équipes vous répondront bientôt.';
        
        // On vide le formulaire mais on garde la langue par défaut
        this.questionForm.reset({ langue: { id: 1 } });
      },
      error: (err: any) => {
        this.isSubmitting = false;
        this.errorMessage = 'Une erreur est survenue lors de l\'envoi. Veuillez réessayer.';
        console.error('Erreur envoi question:', err);
      }
    });
  }
}