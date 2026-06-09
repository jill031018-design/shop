package com.human.shop.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.human.shop.vo.BoardVO;
import com.human.shop.vo.PageVO;


public interface BoardService {
    void insertBoard(BoardVO boardvo,MultipartFile[] files);
    // mapper 인터페이스는 구현체가 없어도 된다
    // mybatis가 알아서 처리합니다
    List<BoardVO> getBoardList(PageVO pageVO);

    //삭제에 대한 서비스를 정의
    void deleteBoard(Long id);
    
    //글 자세히 보기에 대한 서비스.. 서비스를 생각하며 네이밍
    BoardVO detailBoard(Long id);
    //글 수정하기
    void updateBoard(BoardVO boardvo);

    //전체 카운터 하기
    int getCount();
}
