package com.example.demo.service;


import com.example.demo.model.Students;
import com.example.demo.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class StudentSerive {
	private final StudentRepository repository;
	
	public StudentSerive(StudentRepository repository) {
		this.repository = repository;
	}
	
	public List<Students> getAllStudents(){
		return repository.findAll();
	}
	
	public Students saveStudents(Students students) {
	return repository.save(students);
	}
}
