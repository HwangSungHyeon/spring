package com.book.control;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.book.DTO.LoginDTO;
import com.book.DTO.MemberDTO;
import com.book.Repository.MemberRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class MemberController {
	
	@Autowired
	MemberRepository memberRepository;
	
	// 회원 정보 수정 요청
	@PostMapping("/update")
	public String 회원정보수정(MemberDTO memberDTO) {
		
		memberRepository.update(memberDTO);
		
		return "redirect:/mypage";
	}
	
	// 마이페이지 요청
	@GetMapping("/mypage")
	public String mypage(HttpSession session, Model model) {
		// 마이페이지 요청은 현재 로그인한 회원의 정보를 보여주기 위한 페이지 요청이다.
		// 그래서 아무나 요청하면 안되고 로그인한 사람만 볼 수 있고
		//	로그인한 사람의 아이디를 통해 회원정보를 조회해야한다.
		String id = (String)session.getAttribute("user");
		// 로그인 안했다면 null - 로그인페이지로 돌려보내기
		if( id == null ) return "redirect:/signIn";
		
		MemberDTO memberDTO = memberRepository.findById(id);
		
		model.addAttribute("memberDTO", memberDTO);
		
		return "member/myPage";
	}
	
	// 로그아웃 요청
	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();	// 세션 전체 삭제
		return "redirect:/";	// 로그아웃하면 첫페이지로 돌아가기	
	}
	
	
	// 회원가입 작성전에 개인정보 수집 등에 대한 동의 페이지
	@GetMapping("/agree")
	public String agreePage() {
		
		return "member/agree";
	}

	// 회원가입 요청( 회원가입 양식에 작성한 데이터 DB 저장 요청)
	@PostMapping("/signUp")
	public String joinSave( MemberDTO memberDTO) {
		System.out.println( memberDTO.getEmail());
		
		memberRepository.save(memberDTO);
		return "redirect:/signIn"; // 회원가입 처리후 보여줄 페이지 주소
		// redirect: 여기 뒤에는 주소만 작성해야한다.
	}
	
	// 회원가입 페이지 요청
	@GetMapping("/signUp")
	public String joinPage(Model model) {
		
// signUp.html에서 작성하는 회원가입데이터를 MemberDTO객체에
//	저장시키기 위해서 model에 담아 html페이지에 제공한다.
		model.addAttribute("memberDTO", new MemberDTO());
		return "member/signUp";
	}
	
	// 로그인 페이지 요청
	@GetMapping("/signIn")
	public String loginpage(Model model) {
		
		model.addAttribute("loginDTO", new LoginDTO());
		return "member/signIn";
	}
	
	// 로그인 시도 요청( 아이디 , 비밀번호 입력하여 로그인버튼 클릭 )
	@PostMapping("/signIn")
	public String signIn( @ModelAttribute LoginDTO loginDTO, Model model, HttpSession session) {
		
		MemberDTO isSuccess = memberRepository.login( loginDTO );
		
		if(isSuccess == null) { //아이디 또는 비밀번호가 틀리면 테이블조회 결과 null
			model.addAttribute("errorMsg", "아이디 또는 비밀번호가 올바르지 않습니다.");
			return "member/signIn";
		}
		
		// 로그인 성공했다면 세션에 저장하기 - 세션은 연결상태 유지역할
		session.setAttribute("user", loginDTO.getUserId());
		
		return "redirect:/";	// 아이디 비번 맞다면 첫페이지로 강제(redirect) 이동
	}
	
}
