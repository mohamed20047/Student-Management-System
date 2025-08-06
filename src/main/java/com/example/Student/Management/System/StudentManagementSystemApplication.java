package com.example.Student.Management.System;

import com.example.Student.Management.System.Dto.StudentDto;
import com.example.Student.Management.System.controller.StudentController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class StudentManagementSystemApplication {


	public static void main(String[] args) {
		SpringApplication.run(StudentManagementSystemApplication.class, args);

		StudentDto studentDto = new StudentDto("Mohamed Mostafa","Mohamed.5.20047@gmail.com");

	}


	@Bean
	public CommandLineRunner runAtStartup(StudentController controller) {
		return args -> {
			StudentDto student = new StudentDto();
			student.setName("Mohamed Mostafa");
			student.setEmail("mohamed@example.com");

			controller.createStudent(student);

			System.out.println("Student created successfully at startup.");
		};
	}


}
