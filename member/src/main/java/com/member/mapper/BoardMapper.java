package com.member.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.member.DTO.BoardDTO;

@Mapper
public interface BoardMapper {

	void insertBoard(BoardDTO dto);
	List<BoardDTO>selectAllBoards();
	
	BoardDTO selectBoardById(long id);
}
