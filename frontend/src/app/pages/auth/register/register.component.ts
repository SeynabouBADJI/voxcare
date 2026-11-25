import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../../core/services/auth.service';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterLink],
  templateUrl: './register.component.html',
  styleUrl: './register.component.scss'
})
export class RegisterComponent {
  registerForm: FormGroup;
  errorMessage = '';
  successMessage = '';

  constructor(
    private fb: FormBuilder,
    private authService: AuthService,
    private router: Router
  ) {
    this.registerForm = this.fb.group({
      prenom: ['', Validators.required],
      nom: ['', Validators.required],
      email: ['', [Validators.required, Validators.email]],
      password: ['', [Validators.required, Validators.minLength(6)]],
      role: ['PROFESSIONNEL', Validators.required] // Par défaut
    });
  }

  onSubmit() {
    if (this.registerForm.invalid) return;

    // On prépare les données pour Spring Boot
    const userData = {
      ...this.registerForm.value,
      structure: null 
    };

    this.authService.register(userData).subscribe({
      next: () => {
        this.successMessage = 'Compte créé avec succès ! Redirection...';
        
        // Redirection après 2 secondes selon le rôle
        setTimeout(() => {
          const roleChoisi = this.registerForm.value.role;
          if (roleChoisi === 'PROFESSIONNEL' || roleChoisi === 'RELAIS') {
            this.router.navigate(['/professionnel']);
          } else {
            this.router.navigate(['/plateforme']);
          }
        }, 2000);
      },
      error: (err) => {
        this.errorMessage = err.error?.message || 'Erreur lors de l\'inscription.';
        console.error(err);
      }
    });
  }
}