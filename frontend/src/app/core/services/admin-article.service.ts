import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Article {
  id: number;
  titre: string;
  resume: string;
  contenu: string;
  estPublie: boolean;
  estALaUne: boolean;   // ← ajouté
  dateCreation: string;
}

@Injectable({
  providedIn: 'root'
})
export class AdminArticleService {
  private apiUrl = 'http://localhost:8080/api/admin/articles';

  constructor(private http: HttpClient) { }

  getArticlesBrouillon(): Observable<Article[]> {
    return this.http.get<Article[]>(`${this.apiUrl}/brouillons`);
  }

  publierArticle(id: number): Observable<any> {
    return this.http.put(`${this.apiUrl}/${id}/publier`, {});
  }

  // ← nouvelle méthode
  toggleALaUne(id: number): Observable<Article> {
    return this.http.put<Article>(`${this.apiUrl}/${id}/a-la-une`, {});
  }
}