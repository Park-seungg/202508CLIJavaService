package com.ll;

import com.ll.domain.article.controller.ArticleController;
import com.ll.domain.system.controller.SystemController;

import java.util.Scanner;

public class App {
    private Scanner scanner;
    private SystemController systemController;
    private ArticleController articleController;
    App(){
        systemController = AppContext.systemController;
        articleController = AppContext.articleController;
    }
    public void run() {
        systemController.start();
        while(true) {
            Rq rq = systemController.getCommand();
            String actionName = rq.getActionName();

            switch (actionName) {
                case "exit" -> {
                    systemController.stop();
                    return;
                }
                case "write" -> articleController.writeArticle(rq);
                case "detail" -> articleController.showDetail(rq);
                // 추가 search case
                case "search" -> articleController.searchArticles(rq);
            }
        }
    }
}