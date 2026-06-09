package com.human.shop.vo;
import java.time.LocalDateTime;
import java.util.List;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

// import com.human.shop.service.AllArgsConstructor;

@Getter
@Setter
@ToString
// @Builder //객체 만들때 
// @NoArgsConstructor // 객체 만들 때 빈 생성자로 만들어라
// @AllArgsConstructor // 객체 만들 때 생성자에 모든 변수가 있다
public class BoardVO {
    private Long id;
    private String writer;
    private String title;
    private String content;
    private int viewCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private boolean deleted;
    private List<BoardFileVO> flist;
}