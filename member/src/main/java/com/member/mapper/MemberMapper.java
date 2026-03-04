package com.member.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.member.DTO.MemberDTO;

@Mapper
public interface MemberMapper {

	void insertMember(MemberDTO dto); // 회원 저장
	List<MemberDTO>selectAllMembers(); // 목록 출력
}
