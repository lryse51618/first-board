package com.hufs.board;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ArticleController {

    private final ArticleService articleService;

    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }


    @PostMapping("/articles")
    public Article create(@RequestBody Article article) {
        return articleService.create(article.getTitle(), article.getContent(), article.getPassword());
    }

    @GetMapping("/articles") // 같은 주소라도 post냐 get이냐에 따라 스프링이 구분함.
    public List<Article> findAll()  {
        return articleService.findAll();
    }

}