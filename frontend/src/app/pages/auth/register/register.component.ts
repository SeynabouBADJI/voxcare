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
  styleUrls: ['./register.component.scss']
})
export class RegisterComponent {
  registerForm: FormGroup;
  errorMessage = '';
  successMessage = '';
  isLoading = false;

  constructor(
    private fb: FormBuilder,
    private authService: AuthService,
    private router: Router
  ) {
    this.registerForm = this.fb.group({
      role: ['VISITEUR', Validators.required], // Valeur par défaut
      prenom: ['', Validators.required],
      nom: ['', Validators.required],
      email: ['', [Validators.required, Validators.email]],
      password: ['', [Validators.required, Validators.minLength(6)]]
    });
  }

  onSubmit() {
    if (this.registerForm.invalid) {
      // Marquer tous les champs comme touchés pour afficher les erreurs
      this.registerForm.markAllAsTouched();
      return;
    }

    this.isLoading = true;
    this.errorMessage = '';
    this.successMessage = '';

    this.authService.register(this.registerForm.value).subscribe({
      next: (res) => {
        this.isLoading = false;
        this.successMessage = 'Compte créé avec succès ! Redirection...';
        
        // Optionnel : Si ton backend renvoie un token direct à l'inscription
        // this.authService.autoLogin(res); 
        
        setTimeout(() => {
          this.router.navigate(['/login']); // Ou '/professionnel' si connecté direct
        }, 2000);
      },
      error: (err) => {
        this.isLoading = false;
        console.error(err);
        
        // Gestion des erreurs courantes
        if (err.status === 400 && err.error?.message?.includes('Email')) {
          this.errorMessage = 'Cet email est déjà utilisé.';
        } else {
          this.errorMessage = err.error?.message || 'Une erreur est survenue lors de l\'inscription.';
        }
      }
    });
  }
}