import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { SoumissionService, Soumission } from '../../../core/services/soumission.service';

@Component({
  selector: 'app-soumissions-admin',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './soumissions-admin.component.html',
  styleUrl: './soumissions-admin.component.scss'
})
export class SoumissionsAdminComponent implements OnInit {
  soumissions: Soumission[] = [];
  loading = true;

  constructor(private soumissionService: SoumissionService) {}

  ngOnInit(): void {
    this.chargerSoumissions();
  }

  // Ajoutez cette propriété
soumissionSelectionnee: Soumission | null = null;

// Ajoutez ces méthodes
ouvrirLecture(soum: Soumission) {
  this.soumissionSelectionnee = soum;
}

fermerLecture() {
  this.soumissionSelectionnee = null;
}

valider(id: number) {
  if(confirm('Voulez-vous vraiment valider cette soumission ? Elle passera en phase de traduction.')) {
    this.soumissionService.changerStatut(id, 'EN_TRADUCTION').subscribe(() => {
      this.fermerLecture();
      this.chargerSoumissions();
    });
  }
}

  chargerSoumissions() {
    this.loading = true;
    this.soumissionService.getAllSoumissions().subscribe({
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
  

  // valider(id: number, event: Event) {
  //   if(confirm('Voulez-vous vraiment valider cette soumission ?')) {
  //     this.soumissionService.changerStatut(id, 'EN_TRADUCTION').subscribe(() => {
  //       this.chargerSoumissions(); // Recharge la liste
  //     });
  //   }
  // }
}