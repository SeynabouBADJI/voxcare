import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Domaine { id: number; nom: string; }
export interface Langue { id: number; code: string; nom: string; }
export interface Zone { id: number; nom: string; }

@Injectable({
  providedIn: 'root'
})
export class DataService {
  private apiUrl = 'http://localhost:8080/api/public/data';

  constructor(private http: HttpClient) { }

  getDomaines(): Observable<Domaine[]> {
    return this.http.get<Domaine[]>(`${this.apiUrl}/domaines`);
  }

  getLangues(): Observable<Langue[]> {
    return this.http.get<Langue[]>(`${this.apiUrl}/langues`);
  }

  getZones(): Observable<Zone[]> {
    return this.http.get<Zone[]>(`${this.apiUrl}/zones`);
  }
}