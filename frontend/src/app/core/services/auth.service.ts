import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, tap, BehaviorSubject } from 'rxjs';

export interface AuthResponse {
  token?: string;
  role: string;
  nom: string;
  email: string;
}

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private apiUrl = 'http://localhost:8080/api/auth';
  
  // BehaviorSubject pour le Header
  private authStatus = new BehaviorSubject<boolean>(this.isLoggedIn());
  public authStatus$ = this.authStatus.asObservable();

  private currentRole = new BehaviorSubject<string | null>(this.getRole());
  public currentRole$ = this.currentRole.asObservable();

  constructor(private http: HttpClient) { }

  // ✅ 1. Méthode Login
  // login(credentials: any): Observable<AuthResponse> {
  //   return this.http.post<AuthResponse>(`${this.apiUrl}/login`, credentials).pipe(
  //     tap(response => {
  //       localStorage.setItem('token', response.token || 'fake-token');
  //       localStorage.setItem('role', response.role);
  //       localStorage.setItem('nom', response.nom);
        
  //       this.authStatus.next(true);
  //       this.currentRole.next(response.role);
  //     })
  //   );
  // }

  login(credentials: any): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/login`, credentials).pipe(
      tap((response: any) => {
        // On sauvegarde le vrai token JWT
        localStorage.setItem('token', response.token);
        localStorage.setItem('role', response.role);
        localStorage.setItem('nom', response.nom);
        localStorage.setItem('userId', response.id);
        
        this.authStatus.next(true);
        this.currentRole.next(response.role);
      })
    );
}

  // ✅ 2. Méthode Register (C'est celle qui manquait !)
  register(userData: any): Observable<any> {
    return this.http.post(`${this.apiUrl}/register`, userData);
  }

  // ✅ 3. Méthode Logout
  logout() {
    localStorage.removeItem('token');
    localStorage.removeItem('role');
    localStorage.removeItem('nom');
    
    this.authStatus.next(false);
    this.currentRole.next(null);
  }

  // ✅ 4. Vérifier si connecté
  isLoggedIn(): boolean {
    return !!localStorage.getItem('token');
  }

  // ✅ 5. Récupérer le rôle
  getRole(): string | null {
    return localStorage.getItem('role');
  }
}