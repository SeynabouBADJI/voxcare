import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

// On définit l'interface Article pour le typage TypeScript
export interface Article {
  id: number;
  titre: string;
  resume: string;
  contenu: string;
  datePublication: string;
  estPublie: boolean;
  domaine?: {
    id: number;
    nom: string;
  };
}

@Injectable({
  providedIn: 'root'
})
export class ArticleService {
  // L'URL de votre backend Spring Boot
  private apiUrl = 'http://localhost:8080/api/public/articles';

  constructor(private http: HttpClient) { }

  // Méthode pour récupérer la liste des articles
  getArticles(): Observable<Article[]> {
    return this.http.get<Article[]>(this.apiUrl);
  }

  // Méthode pour récupérer un article par son ID
  getArticleById(id: number): Observable<Article> {
    return this.http.get<Article>(`${this.apiUrl}/${id}`);
  }

  getArticlesALaUne(): Observable<Article[]> {
  return this.http.get<Article[]>(`${this.apiUrl}/a-la-une`);
}
}