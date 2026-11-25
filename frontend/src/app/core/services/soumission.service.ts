import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Soumission {
  id: number;
  dateSoumission: string;
  statut: string;
  resume: string;
  informationDetaillee: string;
  professionnel?: { nom: string, prenom: string };
  domaine?: { nom: string };
}

@Injectable({
  providedIn: 'root'
})
export class SoumissionService {
  private apiUrl = 'http://localhost:8080/api/admin/soumissions';

  constructor(private http: HttpClient) { }

  // Récupérer toutes les soumissions
  getAllSoumissions(): Observable<Soumission[]> {
    return this.http.get<Soumission[]>(this.apiUrl);
  }

  // Changer le statut d'une soumission
  changerStatut(id: number, nouveauStatut: string): Observable<any> {
    return this.http.put(`${this.apiUrl}/${id}/statut?nouveauStatut=${nouveauStatut}`, {});
  }
}