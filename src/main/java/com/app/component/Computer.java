package com.app.component;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.ConstructorBinding;

@ConstructorBinding
@ConfigurationProperties(value = "computer")
public class Computer {
	private String model;
	private String brand;
	private String ram;
	private String processor;
	private Double price;
	
	public Computer(String model, String brand, String ram, String processor, Double price) {
		super();
		this.model = model;
		this.brand = brand;
		this.ram = ram;
		this.processor = processor;
		this.price = price;
	}

	@Override
	public String toString() {
		return "Computer [model=" + model + ", brand=" + brand + ", ram=" + ram + ", processor=" + processor
				+ ", price=" + price + "]";
	}
}
