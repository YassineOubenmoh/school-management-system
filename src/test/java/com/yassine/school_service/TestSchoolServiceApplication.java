package com.yassine.school_service;

import org.springframework.boot.SpringApplication;

public class TestSchoolServiceApplication {

	public static void main(String[] args) {
		SpringApplication.from(SchoolServiceApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
