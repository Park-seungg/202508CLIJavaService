package com.ll.domain.article.service;

import com.ll.AppContext;
import com.ll.domain.article.entity.Article;
import com.ll.domain.article.repository.ArticleRepository;

import java.util.List;

public class ArticleService {
    private ArticleRepository repository;

    public ArticleService() {
        this.repository = AppContext.articleRepository;
    }

    public Article writeArticle(String title, String content) {
        Article article = new Article(title, content);
        repository.saveArticle(article);
        return article;
    }

    public Article getArticleById(int id) {
        return repository.getArticleById(id);
    }

    public List<Article> getArticles(String keyword) {
        return repository.getArticles(keyword);
    }

    // 전체 추가
    public Article getArticleDetail(int id) {
        Article article = repository.getArticleById(id);
        if (article != null) {
            article.setViewCount(article.getViewCount() + 1);
            repository.saveArticle(article);
        }
        return article;
    }
}