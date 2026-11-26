// import { Component } from '@angular/core';
// import { RouterOutlet } from '@angular/router';
// import { HeaderComponent } from './shared/header/header.component';

// @Component({
//   selector: 'app-root',
//   imports: [RouterOutlet,HeaderComponent],
//   templateUrl: './app.component.html',
//   styleUrl: './app.component.scss'
// })
// export class AppComponent {
//   title = 'frontend';
// }
import { Component } from '@angular/core';
import { Router, NavigationEnd } from '@angular/router';
import { CommonModule } from '@angular/common';
import { RouterOutlet, RouterLink } from '@angular/router';
import { HeaderComponent } from './shared/header/header.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, RouterOutlet, HeaderComponent],
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.scss']
})
export class AppComponent {
  // Variable pour savoir si on doit afficher le header
  afficherHeader: boolean = true;

  constructor(private router: Router) {
    // On écoute chaque changement de route
    this.router.events.subscribe(event => {
      if (event instanceof NavigationEnd) {
        // On récupère l'URL actuelle (ex: '/', '/login', '/admin')
        const urlActuelle = event.urlAfterRedirects;
        
        // Liste des pages où on NE VEUT PAS le header
        const pagesSansHeader = ['/', '/login', '/register']; 
        
        // Si l'URL actuelle est dans la liste, on cache le header
        if (pagesSansHeader.includes(urlActuelle)) {
          this.afficherHeader = false;
        } else {
          this.afficherHeader = true;
        }
      }
    });
  }
}