import { Component, OnInit, OnDestroy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink, ActivatedRoute } from '@angular/router';
import { ArticleService } from '../../core/services/article.service';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-article-detail',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterLink],
  templateUrl: './article-detail.component.html',
  styleUrls: ['./article-detail.component.scss']
})
export class ArticleDetailComponent implements OnInit, OnDestroy {

  avisApprouves: any[] = [];
  dejaVote = false; // 👈 Nouvelle variable


  
  // Variables Article & Audio
  article: any;
  loading = true;
  isPlaying = false;
  isSupported = 'speechSynthesis' in window;

  // Variables Avis
  avisForm: FormGroup;
  avisEnvoye = false;
  errorMessage = '';

  constructor(
    private route: ActivatedRoute,
    private articleService: ArticleService,
    private fb: FormBuilder,
    private http: HttpClient
  ) {
    // Initialisation du formulaire d'avis
    this.avisForm = this.fb.group({
      noteAccessibilite: [5, [Validators.required, Validators.min(1), Validators.max(10)]],
      noteUtilite: [5, [Validators.required, Validators.min(1), Validators.max(10)]],
      noteImpactPositif: [5, [Validators.required, Validators.min(1), Validators.max(10)]],
      noteImpactNegatif: [5, [Validators.required, Validators.min(1), Validators.max(10)]],
      noteImpressionGenerale: [5, [Validators.required, Validators.min(1), Validators.max(10)]],
      noteRecommandation: [5, [Validators.required, Validators.min(1), Validators.max(10)]],
      commentaire: [''] // Facultatif
    });
  }

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    
    // Chargement de l'article
    this.articleService.getArticleById(id).subscribe({
      next: (data) => {
        this.article = data;
        this.loading = false;
      },
      error: (err) => {
        console.error(err);
        this.loading = false;
      }
    });
    this.http.get<any[]>(`http://localhost:8080/api/public/articles/${id}/avis`)
  .subscribe(data => this.avisApprouves = data);
  }

  // --- GESTION DE L'AUDIO ---
  
  lireArticle(): void {
    if (!this.article || !this.isSupported) return;

    if (this.isPlaying) {
      this.arreterLecture();
      return;
    }

    const texteALire = `
      ${this.article.titre}. 
      Publié le ${new Date(this.article.datePublication).toLocaleDateString('fr-FR')}. 
      Résumé : ${this.article.resume}. 
      Information détaillée : ${this.article.contenu}
    `;

    const utterance = new SpeechSynthesisUtterance(texteALire);
    utterance.lang = 'fr-FR';
    utterance.rate = 1.0;
    utterance.pitch = 1.0;

    utterance.onend = () => { this.isPlaying = false; };
    utterance.onerror = () => { this.isPlaying = false; };

    this.isPlaying = true;
    window.speechSynthesis.speak(utterance);
  }

  arreterLecture(): void {
    window.speechSynthesis.cancel();
    this.isPlaying = false;
  }

  ngOnDestroy(): void {
    this.arreterLecture();
  }

  // --- GESTION DES AVIS ---
  
  envoyerAvis() {
    if (this.avisForm.invalid) return;

    const articleId = this.route.snapshot.paramMap.get('id');
    
    this.http.post(`http://localhost:8080/api/public/articles/${articleId}/avis`, this.avisForm.value)
      .subscribe({
        next: () => {
          this.avisEnvoye = true;
          this.dejaVote = true; // 👈 On note qu'il a voté
          this.avisForm.reset({ /* ... */ });
        },
        error: (err) => {
          // 👇 On intercepte le message d'erreur spécifique du backend
          if (err.error && err.error.message && err.error.message.includes("déjà donné votre avis")) {
            this.dejaVote = true;
            this.errorMessage = "Vous avez déjà donné votre avis sur cet article. Merci !";
          } else {
            this.errorMessage = "Une erreur est survenue lors de l'envoi de votre avis.";
          }
        }
      });
  }
}