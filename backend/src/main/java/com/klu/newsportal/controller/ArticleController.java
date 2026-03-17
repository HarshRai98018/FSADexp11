package com.klu.newsportal.controller;

import com.klu.newsportal.entity.Article;
import com.klu.newsportal.repository.ArticleRepository;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/articles")
@CrossOrigin(origins = "http://localhost:5173")
public class ArticleController {

    private final ArticleRepository articleRepository;

    public ArticleController(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    @GetMapping
    public List<Article> getArticles() {
        return articleRepository.findAll(Sort.by("id"));
    }

    @PostMapping
    public ResponseEntity<?> addArticle(@RequestBody Article article) {
        if (article.getId() == null || article.getTitle() == null || article.getTitle().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("message", "id and title are required"));
        }
        if (articleRepository.existsById(article.getId())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message", "Article id exists"));
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(articleRepository.save(article));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteArticle(@PathVariable Long id) {
        if (!articleRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Article not found"));
        }
        articleRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Article deleted"));
    }
}
