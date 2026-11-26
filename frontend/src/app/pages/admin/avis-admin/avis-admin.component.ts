import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-avis-admin',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './avis-admin.component.html',
  styleUrls: ['./avis-admin.component.scss']
})
export class AvisAdminComponent implements OnInit {
  avisEnAttente: any[] = [];
  loading = true;
  errorMessage = '';

  private apiUrl = 'http://localhost:8080/api/admin/avis';

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    this.chargerAvis();
  }

  chargerAvis() {
    this.loading = true;
    this.http.get<any[]>(`${this.apiUrl}/en-attente`).subscribe({
      next: (data) => {
        this.avisEnAttente = data;
        this.loading = false;
      },
      error: (err) => {
        console.error(err);
        this.errorMessage = "Impossible de charger les avis.";
        this.loading = false;
      }
    });
  }

  approuver(id: number) {
    if (confirm('Voulez-vous approuver cet avis ? Il sera visible sur le site public.')) {
      this.http.put(`${this.apiUrl}/${id}/approuver`, {}).subscribe({
        next: () => {
          this.chargerAvis(); // Recharge la liste
        },
        error: (err) => console.error(err)
      });
    }
  }

  supprimer(id: number) {
    if (confirm('Voulez-vous vraiment supprimer cet avis ? (Spam / Insulte)')) {
      this.http.delete(`${this.apiUrl}/${id}`).subscribe({
        next: () => {
          this.chargerAvis();
        },
        error: (err) => console.error(err)
      });
    }
  }

  // Calcule la moyenne des 6 notes pour l'affichage
  calculerMoyenne(avis: any): number {
    const notes = [
      avis.noteAccessibilite,
      avis.noteUtilite,
      avis.noteImpactPositif,
      avis.noteImpactNegatif,
      avis.noteImpressionGenerale,
      avis.noteRecommandation
    ];
    const somme = notes.reduce((a, b) => a + b, 0);
    return Math.round((somme / notes.length) * 10) / 10; // Arrondi à 1 décimale
  }
}