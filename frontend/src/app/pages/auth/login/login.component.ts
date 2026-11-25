import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../../core/services/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterLink],
  templateUrl: './login.component.html',
  styleUrl: './login.component.scss'
})
export class LoginComponent {
  loginForm: FormGroup;
  errorMessage = '';

  constructor(
    private fb: FormBuilder,
    private authService: AuthService,
    private router: Router
  ) {
    this.loginForm = this.fb.group({
      email: ['', [Validators.required, Validators.email]],
      password: ['', Validators.required]
    });
  }

  onSubmit() {
    if (this.loginForm.invalid) return;

    this.authService.login(this.loginForm.value).subscribe({
      next: (res) => {
        // ✅ Redirection selon le rôle
        if (res.role === 'ADMIN') {
          this.router.navigate(['/admin']);
        } 
        else if (res.role === 'PROFESSIONNEL' || res.role === 'RELAIS') {
          this.router.navigate(['/professionnel']);
        } 
        else {
          // Si c'est un VISITEUR (ou autre rôle non spécifié)
          this.router.navigate(['/plateforme']);
        }
      },
      error: (err) => {
        this.errorMessage = 'Email ou mot de passe incorrect.';
        console.error(err);
      }
    });
  }
}