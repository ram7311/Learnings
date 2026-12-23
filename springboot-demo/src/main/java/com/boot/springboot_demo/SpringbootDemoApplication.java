package com.boot.springboot_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@SpringBootApplication
@ComponentScan(basePackages = {"com.boot.springboot_demo","com.separate"})
public class SpringbootDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootDemoApplication.class, args);
	}

/*	@Bean
	public Tires tireBean(){
		return new Tires();
	}
	*/
/*
	@Bean
	public Car carObject(){
		Tires tiresObject = new Tires();
		return new Car(tiresObject);
	}
	*/

/*	@Bean
	public Car carObject(){
		return new Car(tireBean());
	}
	*/
}
