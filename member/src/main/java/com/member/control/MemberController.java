package com.member.control;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.member.DTO.MemberDTO;
import com.member.mapper.MemberMapper;

@Controller
public class MemberController {

	@Autowired
	MemberMapper memberMapper;
	
	@GetMapping("/member/form")
	public String memberPage(Model model) {
		List<MemberDTO> memberList = memberMapper.selectAllMembers();
		model.addAttribute("memberDTO" , new MemberDTO());
		model.addAttribute("list", memberList);
		return "form";
	}
	
	@GetMapping("/member/add")
	public String addMember(MemberDTO memberDTO) {
//		System.out.println(memberDTO.getName());
//		System.out.println(memberDTO.getAge());
//		System.out.println(memberDTO.getEmail());
		memberMapper.insertMember(memberDTO);
		return "redirect:/member/form";
	}
}
