package com.human.shop.controller;

import org.springframework.stereotype.Controller;

import com.human.shop.service.MemberService;
import com.human.shop.vo.MemberVO;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@Controller
@RequiredArgsConstructor //멤버 서비스 주입
public class MemberController {
    private final MemberService memberService;

    @PostMapping("/members")
    public String postMethodName(@ModelAttribute MemberVO memberVO) {
        memberService.join(memberVO);
        return "redirect:/";
    }
}
