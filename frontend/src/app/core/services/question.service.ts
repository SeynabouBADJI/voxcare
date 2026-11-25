import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Question {
  id: number;
  contenu: string;
  dateAppel: string;
  estTraitee: boolean;
}

@Injectable({
  providedIn: 'root'
})
export class QuestionService {
  private apiUrl = 'http://localhost:8080/api/admin/questions';

  constructor(private http: HttpClient) { }

  getAllQuestions(): Observable<Question[]> {
    return this.http.get<Question[]>(this.apiUrl);
  }

  traiterQuestion(id: number): Observable<any> {
    return this.http.put(`${this.apiUrl}/${id}/traiter`, {});
  }

  // Remplacer la méthode traiterQuestion par celle-ci
  repondreQuestion(id: number, reponse: string): Observable<any> {
    return this.http.put(`${this.apiUrl}/${id}/repondre`, { reponse });
  }
}