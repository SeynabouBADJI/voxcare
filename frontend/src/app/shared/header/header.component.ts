import { Component, OnInit } from '@angular/core';
import { RouterLink, RouterLinkActive, Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { AuthService } from '../../core/services/auth.service';

@Component({
  selector: 'app-header',
  standalone: true,
  imports: [RouterLink, RouterLinkActive, CommonModule],
  templateUrl: './header.component.html',
  styleUrl: './header.component.scss'
})
export class HeaderComponent implements OnInit {
  isLoggedIn = false;
  role: string | null = '';

  constructor(private authService: AuthService, private router: Router) {}

  ngOnInit() {
    // ✅ On s'abonne aux changements
    this.authService.authStatus$.subscribe(status => {
      this.isLoggedIn = status;
    });
    
    this.authService.currentRole$.subscribe(role => {
      this.role = role;
    });
  }

  logout() {
    this.authService.logout();
    this.router.navigate(['/login']); // On renvoie vers la page de login après déconnexion
  }
}