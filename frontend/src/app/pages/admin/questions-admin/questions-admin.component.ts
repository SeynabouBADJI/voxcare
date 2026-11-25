import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { QuestionService, Question } from '../../../core/services/question.service';

@Component({
  selector: 'app-questions-admin',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterLink],
  templateUrl: './questions-admin.component.html',
  styleUrl: './questions-admin.component.scss'
})
export class QuestionsAdminComponent implements OnInit {
  questions: Question[] = [];
  loading = true;
  
  // Pour le modal
  questionSelectionnee: Question | null = null;
  reponseForm: FormGroup;

  constructor(
    private questionService: QuestionService,
    private fb: FormBuilder
  ) {
    this.reponseForm = this.fb.group({
      reponse: ['', Validators.required]
    });
  }

  ngOnInit(): void {
    this.chargerQuestions();
  }

  chargerQuestions() {
    this.loading = true;
    this.questionService.getAllQuestions().subscribe({
      next: (data) => {
        this.questions = data;
        this.loading = false;
      },
      error: (err: any) => {
        console.error(err);
        this.loading = false;
      }
    });
  }

  ouvrirModalReponse(question: Question) {
    this.questionSelectionnee = question;
    this.reponseForm.reset();
  }

  fermerModal() {
    this.questionSelectionnee = null;
  }

  envoyerReponse() {
    if (this.reponseForm.invalid || !this.questionSelectionnee) return;

    const reponse = this.reponseForm.value.reponse;
    this.questionService.repondreQuestion(this.questionSelectionnee.id, reponse).subscribe({
      next: () => {
        this.fermerModal();
        this.chargerQuestions(); // Recharge la liste (la question disparaît)
      },
      error: (err: any) => console.error(err)
    });
  }
}