package com.member.control;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.member.DTO.AttendanceDTO;
import com.member.mapper.TraineeMapper;

@Controller
public class TraineeController {

	@Autowired
	TraineeMapper traineeMapper;
	
	@GetMapping("/trainee")
	public String traineePage(Model model) {
		model.addAttribute("list", traineeMapper.selectAllTrainees());
		return "trainee";
	}
	
	@PostMapping("/trainee/save")
	public String saveAttendance(@RequestParam("traineeId") List<Integer> traineeIds,
								 @RequestParam("status") List<String> statuses) {
		List<AttendanceDTO> list = new ArrayList<>();
		 for(int i=0; i<traineeIds.size(); i++) {
			 AttendanceDTO dto = new AttendanceDTO();
	         dto.setTraineeId(traineeIds.get(i));
	         dto.setStatus(statuses.get(i));
	         list.add(dto);
		 }
		 traineeMapper.insertAttendanceList(list);
	     return "redirect:/trainee";
	}
	
	@GetMapping("/attendance/today")
	public String todayAttendance(Model model) {
		// 오늘 출결 데이터 조회
		List<AttendanceDTO> list = traineeMapper.selectTodayAttendance();
		
		// 데이터가 없을때
		if(list.isEmpty()) {
			model.addAttribute("emptyMsg", "오늘 출결 데이터가 없습니다.");
		} else {
			model.addAttribute("list", list);
			
			// 데이터 가져오기
			List<Map<String, Object>> stats = traineeMapper.selectAttendanceStats();
			
			Map<String, Object> statsMap = new java.util.HashMap<>();
	        for (Map<String, Object> row : stats) {
	        	Object statusKey = row.get("STATUS") != null ? row.get("STATUS") : row.get("status");
	        	Object countValue = row.get("COUNT") != null ? row.get("COUNT") : row.get("count");
	            
	        	if (statusKey != null) {
	        	       statsMap.put(String.valueOf(statusKey), countValue);
	        	   }
	        }
	        model.addAttribute("statsMap", statsMap);
		}
		return "attendanceList";
	}
}
