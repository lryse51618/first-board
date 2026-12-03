package com.hufs.board;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ArticleUpdateRequest {
    @NotBlank
    private String title;

    @NotBlank
    private String content;

    @NotBlank
    private String password;
}
