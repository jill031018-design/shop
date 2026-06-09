package com.human.shop.mapper;
import com.human.shop.vo.BoardVO;
import com.human.shop.vo.PageVO;

import org.apache.ibatis.annotations.Mapper;
import java.util.List;

//데이터 베이스 작업을 하는게 역할
@Mapper
public interface BoardMapper {
    public void insertBoard(BoardVO boardvo);
    //selectBoardList이름만 보면 보드에 검색해서 리스트로 가져오겠다 느깜
    List<BoardVO> selectBoardList(PageVO pageVO);
    //삭제요청 - 아이디를 조건으로 삭제하겠다
    void deleteById(Long id);

    //id로 튜플하나 가져오자
    BoardVO getBoardById(Long Id);

    void updateById(BoardVO boardvo);
    int getCount();

}

