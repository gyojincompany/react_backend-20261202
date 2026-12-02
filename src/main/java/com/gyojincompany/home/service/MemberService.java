package com.gyojincompany.home.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.gyojincompany.home.entity.Member;
import com.gyojincompany.home.repository.MemberRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberService {
	
	private final MemberRepository memberRepository;
	
	//모든 회원 리스트 조회 메서드
	public List<Member> getList() {
		return memberRepository.findAll();
	}
	
	//회원 아이디로 회원1명 조회 메서드
	public Member getMember(Long id) {
		return memberRepository.findById(id).orElse(null);
		//해당 아이디의 member가 없으면 null로 반환해라
	}
	
	//새로운 회원 등록 메서드
	public Member create(Member member) {
		return memberRepository.save(member);
	}
	
	//기존 회원정보 수정 메서드
	public Member update(Long id, Member member) {
		Member oldMember = memberRepository.findById(id).orElse(null);
		if(oldMember == null) {
			return null;
		}
		oldMember.setName(member.getName());
		oldMember.setEmail(member.getEmail());
		oldMember.setAge(member.getAge());
		return memberRepository.save(oldMember);
	}
	
	//회원아이디로 회원 삭제 메서드
	public void delete(Long id) {
		memberRepository.deleteById(id);
	}
	
	
}
