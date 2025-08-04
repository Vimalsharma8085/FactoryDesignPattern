package com.example.FactoryDesignPattern;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FactoryDesignPatternApplication {

	public static void main(String[] args) {
		SpringApplication.run(FactoryDesignPatternApplication.class, args);
		System.out.println("*************************************************************");
		System.out.println("**************** -START-PROJECT-*****************************");
		System.out.println("**************************************************************");


		Employee webDeveloper = EmployeeFactory.getEmployee("WEB DEVELOPER");
		int salary = webDeveloper.salary();
		System.out.println(salary);

	}

}
