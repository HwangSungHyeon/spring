package com.member.control;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.member.DTO.BoardDTO;
import com.member.mapper.BoardMapper;

@Controller
public class BoardController {
	
	@Autowired
	BoardMapper boardMapper;

	@GetMapping("/board")
	public String boardPage(Model model) {
		model.addAttribute("boardDTO", new BoardDTO());
		return "board";
	}
	
	@GetMapping("/board/add")
	public String addBoard(BoardDTO boardDTO, RedirectAttributes re) {
		boardMapper.insertBoard(boardDTO);
		
		re.addFlashAttribute("msg", "등록이 완료되었습니다.");
		return "redirect:/board";
	}
	
	@GetMapping("/board/list")
	public String boardListPage(Model model) {
		List<BoardDTO> boardList = boardMapper.selectAllBoards();
		model.addAttribute("list", boardList);
		return "boardList";
	}
	
	@GetMapping("/details")
	public String boardDetailsPage(@RequestParam("id") long id, Model model, RedirectAttributes re) {
		BoardDTO board = boardMapper.selectBoardById(id);
		
		// 조회 결과가 없을 경우
		if(board == null) {
			re.addFlashAttribute("msg", "존재하지 않는 게시글입니다.");
			return "redirect:/board/list";
		}
		model.addAttribute("board", board);
		return "boardDetails";
	}
}
