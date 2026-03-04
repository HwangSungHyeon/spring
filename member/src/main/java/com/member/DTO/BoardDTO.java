package com.member.DTO;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BoardDTO {

	private long id;
	private String title;
	private String author;
	private String detail;
	private Date createdAt;
}
