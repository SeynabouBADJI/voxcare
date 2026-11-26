import { Routes } from '@angular/router';

// Import des composants publics
import { LandingComponent } from './pages/landing/landing.component';
import { LoginComponent } from './pages/auth/login/login.component';
import { RegisterComponent } from './pages/auth/register/register.component';

// Import des composants de la plateforme (protégés)
import { HomeComponent } from './pages/home/home.component';
import { ArticlesListComponent } from './pages/articles-list/articles-list.component';
import { ArticleDetailComponent } from './pages/article-detail/article-detail.component';
import { AProposComponent } from './pages/a-propos/a-propos.component';
import { ContactComponent } from './pages/contact/contact.component';
import { ProfessionnelComponent } from './pages/professionnel/professionnel.component';

// Import des composants Admin
import { DashboardComponent } from './pages/admin/dashboard/dashboard.component';
import { SoumissionsAdminComponent } from './pages/admin/soumissions-admin/soumissions-admin.component';

// Import du Garde de sécurité
import { AuthGuard } from './core/guards/auth.guard';
import { PoserQuestionComponent } from './pages/poser-question/poser-question.component';
import { QuestionsAdminComponent } from './pages/admin/questions-admin/questions-admin.component';
import { MesQuestionsComponent } from './pages/mes-questions/mes-questions.component';
import { ArticlesAdminComponent } from './pages/admin/articles-admin/articles-admin.component';
import { AvisAdminComponent } from './pages/admin/avis-admin/avis-admin.component';

export const routes: Routes = [
  
  // ==========================================
  // --- ROUTES PUBLIQUES (Accessibles à tous) ---
  // ==========================================
  { path: '', component: LandingComponent },            // Page d'accueil vitrine
  { path: 'login', component: LoginComponent },         // Connexion
  { path: 'register', component: RegisterComponent },   // Inscription

  // ==========================================
  // --- ROUTES PROTÉGÉES (Nécessitent d'être connecté) ---
  // ==========================================
  
  // La plateforme (ancienne page d'accueil avec les articles)
  { path: 'plateforme', component: HomeComponent, canActivate: [AuthGuard] },
  
  // Navigation dans la plateforme
  { path: 'articles', component: ArticlesListComponent, canActivate: [AuthGuard] },
  { path: 'articles/:id', component: ArticleDetailComponent, canActivate: [AuthGuard] },
  { path: 'a-propos', component: AProposComponent, canActivate: [AuthGuard] },
  { path: 'poser-question', component: PoserQuestionComponent, canActivate: [AuthGuard] },
  { path: 'contact', component: ContactComponent, canActivate: [AuthGuard] },
  { path: 'mes-questions', component: MesQuestionsComponent, canActivate: [AuthGuard] },


  // Espace Professionnel
  { path: 'professionnel', component: ProfessionnelComponent, canActivate: [AuthGuard] },

  // Espace Admin
  { path: 'admin', component: DashboardComponent, canActivate: [AuthGuard] },
  { path: 'admin/soumissions', component: SoumissionsAdminComponent, canActivate: [AuthGuard] },
  { path: 'admin/questions', component: QuestionsAdminComponent, canActivate: [AuthGuard] },
  { path: 'admin/articles', component: ArticlesAdminComponent, canActivate: [AuthGuard] },
  { path: 'admin/avis', component: AvisAdminComponent, canActivate: [AuthGuard]},

  // ==========================================
  // --- REDIRECTION PAR DÉFAUT ---
  // ==========================================
  // Si l'URL n'existe pas, on renvoie vers la page d'accueil
  { path: '**', redirectTo: '' } 
];