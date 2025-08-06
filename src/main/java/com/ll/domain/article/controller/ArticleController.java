package com.ll.domain.article.controller;

import com.ll.AppContext;
import com.ll.Rq;
import com.ll.domain.article.entity.Article;
import com.ll.domain.article.service.ArticleService;

import java.util.List;
import java.util.Scanner;

public class ArticleController {
    private Scanner scanner;
    private ArticleService articleService;
    public ArticleController() {
        scanner = AppContext.scanner;
        this.articleService = AppContext.articleService;
    }

    // 조회수 println 추가
    public void listArticles(Rq rq) {
        String keyword = rq.getParam(0, "");
        if (keyword.isEmpty()) {
            System.out.println("검색 키워드를 입력해주세요.");
            return;
        }

        List<Article> articles = articleService.getArticles(keyword);
        if (articles.isEmpty()) {
            System.out.println("검색 결과가 없습니다.");
            return;
        }

        System.out.println("번호 | 제목       | 등록일          | 조회수");
        System.out.println("--------------------------------------------");
        for (int i = articles.size() - 1; i >= 0; i--) {
            Article article = articles.get(i);
            System.out.printf("%d | %s | %s | %d%n", article.getId(), article.getTitle(), article.getRegDate(), article.getViewCount());
        }
        System.out.println();
    }
    // Article article = articleService.getArticleDetail(id); 추가
    // System.out.println("조회수: " + article.getViewCount()); 추가
    public void showDetail(Rq rq) {
        int id = rq.getParamAsInt(0, -1);
        if (id == -1) {
            System.out.println("유효하지 않은 id 입니다.");
            return;
        }

        Article article = articleService.getArticleDetail(id); // 조회수 증가 포함
        if (article == null) {
            System.out.println("=> 게시글이 존재하지 않습니다.");
            return;
        }

        System.out.println("번호: " + article.getId());
        System.out.println("제목: " + article.getTitle());
        System.out.println("내용: " + article.getContent());
        System.out.println("등록일: " + article.getRegDate());
        System.out.println("조회수: " + article.getViewCount()); // 출력에 조회수 추가 (요구사항에 없지만 유용)
    }
    // 전체 추가
    public void searchArticles(Rq rq) {
        String keyword = rq.getParam(0, "");
        if (keyword.isEmpty()) {
            System.out.println("검색 키워드를 입력해주세요.");
            return;
        }

        List<Article> articles = articleService.getArticles(keyword);
        if (articles.isEmpty()) {
            System.out.println("검색 결과가 없습니다.");
            return;
        }

        System.out.println("번호 | 제목       | 등록일          | 조회수");
        System.out.println("--------------------------------------------");
        for (int i = articles.size() - 1; i >= 0; i--) {
            Article article = articles.get(i);
            System.out.printf("%d | %s | %s | %d%n", article.getId(), article.getTitle(), article.getRegDate(), article.getViewCount());
        }
        System.out.println();
    }
}