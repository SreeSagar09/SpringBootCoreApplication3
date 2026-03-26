package com.app.component;

import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "student", ignoreInvalidFields = true)
public class Student {
	private Integer sId;
	private String sName;
	private Integer age;
	private List<Course> courses;
	
	public Integer getsId() {
		return sId;
	}
	
	public void setsId(Integer sId) {
		this.sId = sId;
	}
	
	public String getsName() {
		return sName;
	}
	
	public void setsName(String sName) {
		this.sName = sName;
	}
	
	public Integer getAge() {
		return age;
	}
	
	public void setAge(Integer age) {
		this.age = age;
	}
	
	public List<Course> getCourses() {
		return courses;
	}
	
	public void setCourses(List<Course> courses) {
		this.courses = courses;
	}

	@Override
	public String toString() {
		return "Student [sId=" + sId + ", sName=" + sName + ", age=" + age + ", courses=" + courses + "]";
	}
	
}
