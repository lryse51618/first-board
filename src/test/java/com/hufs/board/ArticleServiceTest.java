package com.hufs.board;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class ArticleServiceTest {

    @Autowired
    private ArticleService articleService; //ArticleService 타입 변수를 하나 만든 것.


    @Test
    void 게시글_생성_테스트() {

        //service에서 article객체를 하나 만들어서 saved에 담음/ 그리고 내가 넣은 제목과 내용이 저장 후에도 그대로인지 확인
        Article saved = articleService.create("제목제목" , "테스트중" ,"0102");

        assertEquals("테스트중", saved.getContent());
    }



    @Test
    void 게시글_수정_테스트() {

        Article saved = articleService.create("원래제목" , "원래내용" , "0102");
        Article updated = articleService.update(saved.getId(), "바뀐제목" , "바뀐내용" ,"0102");
        assertEquals("바뀐제목", updated.getTitle());
        assertEquals("바뀐내용", updated.getContent());
    }

    @Test
    void 게시글_수정_비밀번호_틀림_테스트() {
        Article saved = articleService.create("제목" , "내용" , "0102");
        assertThrows(RuntimeException.class, () -> {
            articleService.update(saved.getId(), "바뀐제목", "바뀐내용", "0000");
        });

    }



//삭제를 성공시키고 진짜 없어졌나? 확인.
    @Test
    void 게시글_삭제_테스트() {
        //우선 글을 하나 만들어주기
        Article saved = articleService.create("취준 시작" , "할수있다" , "0102");
        articleService.delete(saved.getId() , "0102");
        assertThrows(RuntimeException.class, () -> {
            articleService.findById(saved.getId()); //findById 안에 .orElseThrow()가 있었음. 글이 없으면 에러 터뜨리게 돼있음.
        });

    }

//삭제 자체가 에러가 되어야 하는 상황.
    @Test
    void 게시글_삭제_비밀번호_틀림_테스트() {
        Article saved = articleService.create("제목", "내용", "0102");

        assertThrows(RuntimeException.class, () -> {
            articleService.delete(saved.getId(), "0000");
        });
    }
}
