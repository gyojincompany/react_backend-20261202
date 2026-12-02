package com.gyojincompany.home.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gyojincompany.home.entity.Member;
import com.gyojincompany.home.service.MemberService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class MemberController {
	
	private final MemberService memberService;
	
	//모든 회원 리스트 반환 요청 처리
	@GetMapping("/list")
	public List<Member> getList() {
		return memberService.getList();
	}
	
	//id로 회원 정보 조회 요청 처리
	@GetMapping("/{id}")
	public Member getMember(@PathVariable("id") Long id) {
		return memberService.getMember(id);
	}
	
	//회원 가입 요청 처리
	@PostMapping("/signUp")
	public Member create(@RequestBody Member member) {
		return memberService.create(member);
	}
	
	//회원 정보 수정 요청 처리
	@PutMapping("/{id}")
	public Member update(@PathVariable("id") Long id, @RequestBody Member member) {
		return memberService.update(id, member);
	}
	
	//회원 삭제 요청 처리
	@DeleteMapping("/{id}")
	public String delete(@PathVariable("id") Long id) {
		memberService.delete(id);
		return "회원이 삭제되었습니다";
	}
	
}
