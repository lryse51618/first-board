package com.hufs.board;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;



@Data
public class ArticleCreateRequest {

    @NotBlank              // title 비면 거부
    private String title;

    @NotBlank              // content 비면 거부
    private String content;

    @NotBlank              // password 비면 거부
    private String password;
}
