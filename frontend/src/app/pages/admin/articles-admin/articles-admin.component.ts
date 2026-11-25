import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { AdminArticleService, Article } from '../../../core/services/admin-article.service';

@Component({
  selector: 'app-articles-admin',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './articles-admin.component.html',
  styleUrl: './articles-admin.component.scss'
})
export class ArticlesAdminComponent implements OnInit {
  articles: Article[] = [];
  loading = true;

  constructor(private articleService: AdminArticleService) {}

  ngOnInit(): void {
    this.chargerArticles();
  }

  chargerArticles(): void {
    this.loading = true;
    this.articleService.getArticlesBrouillon().subscribe({
      next: (data: Article[]) => {
        this.articles = data;
        this.loading = false;
      },
      error: (err: any) => {
        console.error(err);
        this.loading = false;
      }
    });
  }

  toggleALaUne(id: number): void {
    this.articleService.toggleALaUne(id).subscribe({
      next: () => this.chargerArticles(),
      error: (err: any) => console.error(err)
    });
  }

  publier(id: number): void {
    if (confirm('Voulez-vous vraiment publier cet article sur le site public ?')) {
      this.articleService.publierArticle(id).subscribe({
        next: () => this.chargerArticles(),
        error: (err: any) => console.error(err)
      });
    }
  }
}