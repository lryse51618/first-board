package com.hufs.board;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ArticleController {

    private final ArticleService articleService;

    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }


    @PostMapping("/articles")
    public ArticleResponse create(@RequestBody @Valid ArticleCreateRequest request) {
        Article saved = articleService.create(request.getTitle(), request.getContent(), request.getPassword());
        return new ArticleResponse(saved.getId(), saved.getTitle(), saved.getContent(), saved.getCreatedAt().toString());
    }

    @GetMapping("/articles") // 같은 주소라도 post냐 get이냐에 따라 스프링이 구분함.
    public List<ArticleResponse> findAll() {
        List<Article> articles = articleService.findAll();
        List<ArticleResponse> responses = new java.util.ArrayList<>();
        for (int i = 0; i < articles.size(); i++) {
            Article a = articles.get(i);
            responses.add(new ArticleResponse(a.getId(), a.getTitle(), a.getContent(), a.getCreatedAt().toString()));
        }
        return responses;
    }

    @GetMapping("/articles/{id}")
    public ArticleResponse findById(@PathVariable Long id) {
        Article saved = articleService.findById(id);
        return new ArticleResponse(saved.getId(), saved.getTitle(), saved.getContent(), saved.getCreatedAt().toString());
        }

    @PutMapping("/articles/{id}")
    public ArticleResponse update(@PathVariable Long id, @RequestBody @Valid ArticleUpdateRequest request) {
        Article saved = articleService.update(id, request.getTitle(), request.getContent(), request.getPassword());
        return new ArticleResponse(saved.getId(), saved.getTitle(), saved.getContent(), saved.getCreatedAt().toString());
    }

    @DeleteMapping("/articles/{id}")
    public void delete(@PathVariable Long id, @RequestBody @Valid ArticleUpdateRequest request) {
        articleService.delete(id, request.getPassword());
    }
    }

