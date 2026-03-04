package com.book.Entity;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class User {

	private long id;
	private String userId;
	private String password;
	private String address;
	private String tel;
	private LocalDateTime createdAt;
}
