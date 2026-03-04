package com.member.DTO;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AttendanceDTO {
	
	private long attendanceId;
	private int traineeId;
	private String name;
	private Date attDate;
	private String status;

}
