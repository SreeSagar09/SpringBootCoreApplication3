package com.app.component;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class TestRunner implements ApplicationRunner {
	
	@Autowired
	private Employee employee;
	
	@Autowired
	private Student student;
	
	@Autowired
	private Address address;
	
	@Autowired
	private Computer computer;
	
	@Override
	public void run(ApplicationArguments args) throws Exception {
		System.out.println(employee);
		System.out.println(student);
		System.out.println(address);
		System.out.println(computer);
	}

}
