import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-soumissions-admin',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './soumissions-admin.component.html',
  styleUrls: ['./soumissions-admin.component.scss']
})
export class SoumissionsAdminComponent implements OnInit {
  soumissions: any[] = [];
  loading = true;
  soumissionSelectionnee: any = null;

  private apiUrl = 'http://localhost:8080/api/admin/soumissions';

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    this.chargerSoumissions();
  }

  chargerSoumissions() {
    this.loading = true;
    this.http.get<any[]>(this.apiUrl).subscribe({
      next: (data) => {
        this.soumissions = data;
        this.loading = false;
      },
      error: (err) => {
        console.error(err);
        this.loading = false;
      }
    });
  }

  ouvrirLecture(soum: any) {
    this.soumissionSelectionnee = soum;
  }

  fermerLecture() {
    this.soumissionSelectionnee = null;
  }

  valider(id: number) {
    this.http.put(`${this.apiUrl}/${id}/valider`, {}).subscribe({
      next: () => {
        this.fermerLecture();
        this.chargerSoumissions();
      },
      error: (err) => console.error(err)
    });
  }

  publier(id: number) {
  if(confirm('Voulez-vous vraiment publier cet article sur le site public ?')) {
    // 👇 Ajout de { responseType: 'text' }
    this.http.put(`${this.apiUrl}/${id}/publier`, {}, { responseType: 'text' }).subscribe({
      next: () => {
        this.fermerLecture();
        this.chargerSoumissions();
      },
      error: (err) => console.error(err)
    });
  }
}

  toggleALaUne(id: number) {
    this.http.put(`${this.apiUrl}/${id}/a-la-une`, {}).subscribe({
      next: () => this.chargerSoumissions(),
      error: (err) => console.error(err)
    });
  }
}