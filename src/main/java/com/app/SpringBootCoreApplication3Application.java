package com.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

import com.app.component.Student;

@SpringBootApplication
@ConfigurationPropertiesScan(basePackageClasses = {Student.class})
public class SpringBootCoreApplication3Application {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootCoreApplication3Application.class, args);
		System.out.println("From SpringBootCoreApplication3Application class run method");
	}

}
