package org.example.tpo_04_t2.services;

import org.example.tpo_04_t2.domain.Article;
import org.example.tpo_04_t2.exceptions.ResourceNotFoundException;
import org.example.tpo_04_t2.infrastructure.ArticleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }

    public Optional<Article> getArticleById(Long id) {
        return articleRepository.findById(id);
    }

    public Optional<Article> getArticlesByTitle(String title) {
        return articleRepository.findByTitle(title);
    }

    public List<Article> getArticlesByAuthorEmail(String email) {
        return articleRepository.findAllByAuthorEmail(email);
    }

    public Article addArticle(Article article) {
        return articleRepository.save(article);
    }

    public Article updateArticle(Long id, Article articleAttr) {
        return articleRepository.findById(id)
                .map(article -> {
                    article.setTitle(articleAttr.getTitle());
                    article.setAuthor(articleAttr.getAuthor());
                    article.setBlog(articleAttr.getBlog());
                    System.out.println("Article with id " + id + " has been updated!");
                    return articleRepository.save(article);
                }).orElseThrow(() -> new ResourceNotFoundException("Article not found with id: " + id));
    }

    public void deleteArticle(Long id) {
        if (!articleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Article not found with id: " + id);
        }
        System.out.println("Article with id " + id + " has been deleted!");
        articleRepository.deleteById(id);
    }

}
