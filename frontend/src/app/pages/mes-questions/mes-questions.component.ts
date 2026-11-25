import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-mes-questions',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './mes-questions.component.html',
  styleUrl: './mes-questions.component.scss'
})
export class MesQuestionsComponent implements OnInit {
  questions: any[] = [];
  loading = true;

  constructor(private http: HttpClient) {}

  ngOnInit() {
    const userId = localStorage.getItem('userId') || '1';
    this.http.get<any[]>(`http://localhost:8080/api/user/questions?userId=${userId}`).subscribe({
      next: (data) => {
        this.questions = data;
        this.loading = false;
      },
      error: () => this.loading = false
    });
  }
}