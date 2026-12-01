package com.hufs.board;

//Article 때와 다르게 비밀버호만 쏙 뺌!!

public class ArticleResponse {

    //값을 담을 상자를 만들어줌
    private Long id;
    private String title;
    private String content;
    private String createdAt;

    public ArticleResponse(Long id, String title,String content, String createdAt) {

        //아까 만든 상자에 물건을 넣음.
        this.id = id;
        this.title = title;
        this.content = content;
        this.createdAt = createdAt;
    }

    //private라 값을 못 꺼내주니까 getter라는 값을 꺼내주는 메서드를 만듦
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public String getCreatedAt() {
        return createdAt;
    }
}


