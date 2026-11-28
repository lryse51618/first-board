package com.hufs.board;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ArticleService {

    // 레포지토리 담아둘 칸
   private final ArticleRepository articleRepository;

   // 생성자 코드. 생성자 실행해서 실제 레포지토리를 모셔옴
   public ArticleService(ArticleRepository articleRepository){
       this.articleRepository = articleRepository;
   }

   //바깥에서 제목,내용,비번 이렇게 3개 받고..
    public Article create(String title, String content, String password) {
        // 새 Article 객체 만들고 받은 값 넣고
       Article article = new Article();
       article.setTitle(title);
       article.setContent(content);
       article.setPassword(password);
       article.setCreatedAt(LocalDateTime.now()); //작성시간은 서버가 자동으로 현재 시각을 넣어줌

        //Repository한테 이거DB에 저장해! 하고 넘김 저장하고 DB가 1번으로 저장완료~하고 알려줌.
        //왜냐면 나중에 사용자한테 너 글 1번으로 등록됐다고 알려줘야 하니깐!!
        return articleRepository.save(article);

    }
    //자 이제 글 조회 목록~메서드~~만들기
    public List<Article> findAll() {
        return articleRepository.findAll();
    }

}
