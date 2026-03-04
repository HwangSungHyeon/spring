package com.book.Repository;

import org.apache.ibatis.annotations.Mapper;

import com.book.DTO.LoginDTO;
import com.book.DTO.MemberDTO;

@Mapper
public interface MemberRepository {

	// 입력한 회원 가입 데이터 저장 메서드
	public int save(MemberDTO memberDTO);

	public MemberDTO login(LoginDTO loginDTO);

	public MemberDTO findById(String id);

	public void update(MemberDTO memberDTO);
}
