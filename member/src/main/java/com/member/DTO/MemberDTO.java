package com.member.DTO;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MemberDTO {
	
	private long id;
	private String name;
	private int age;
	private String email;
	private Date createdAt;
}
