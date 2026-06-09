package com.human.shop.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.human.shop.vo.MemberVO;

@Mapper
public interface MemberMapper {
    MemberVO findByLoginId(String loginId);
    void insertMember(MemberVO memberVO);
}
