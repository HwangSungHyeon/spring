package com.member.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

import com.member.DTO.AttendanceDTO;
import com.member.DTO.TraineeDTO;

@Mapper
public interface TraineeMapper {

	List<TraineeDTO> selectAllTrainees();
	void insertAttendanceList(List<AttendanceDTO> list);
	
	List<AttendanceDTO> selectTodayAttendance();
	List<Map<String, Object>> selectAttendanceStats();
}
