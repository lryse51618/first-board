package com.hufs.board;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;

import java.time.LocalDateTime;


@Entity
@Getter
public class Article {

    @Id //이 필드는 PK이다
    @GeneratedValue(strategy = GenerationType.IDENTITY) //이 필드 값은 자동 생성된다
    private Long id;


    private String title;
    private String content;
    private String password;
    private LocalDateTime createdAt;

    public void setTitle(String title){
        this.title = title;
    }

    public void setContent(String content){
        this.content = content;
    }

    public void setPassword(String password){
        this.password = password;
    }

    public void setCreatedAt(LocalDateTime createdAt){
        this.createdAt = createdAt;
    }




}
