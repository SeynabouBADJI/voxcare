import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ArticleService, Article } from '../../core/services/article.service';
import { RouterLink } from '@angular/router'; // Ajoutez ceci


@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.scss']
  
})
export class HomeComponent implements OnInit {
  articles: Article[] = [];
  loading = true;
  errorMessage = '';

  constructor(private articleService: ArticleService) {}

  ngOnInit(): void {
  // ✅ On utilise la nouvelle méthode
  this.articleService.getArticlesALaUne().subscribe(data => {
    this.articles = data;
  });
}
}