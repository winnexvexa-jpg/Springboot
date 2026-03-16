package com.example.demo.controller;


import com.example.demo.model.Students;
import com.example.demo.service.StudentSerive;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/students")
public class StudentController {
	private final StudentSerive service ;
	
	public StudentController(StudentSerive service) {
		this.service = service;
	}
	
	@GetMapping
	public List<Students> getAll(){
		return service.getAllStudents();
	}
	
	@PostMapping
	public Students create(@RequestBody Students students) {
		return service.saveStudents(students);
	}
}
