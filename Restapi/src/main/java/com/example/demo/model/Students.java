package com.example.demo.model;
 
import jakarta.persistence.*;
import java.time.LocalDate;


@Entity
@Table(name = "students")
public class Students {
	@Id
	private Long id;
	private String name;
	private String email;
	private String department;
	
	@Column(name = "enrollment_date")
	private LocalDate erollmentDate;
	private Double gpa;
	private Boolean active;
	
	
	public Students() {}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	
	
	public String getName() {
		return name;
	}
	public void  setName(String name) {
		this.name = name;
	}
	
	
	public String getEmail() {
		return email;
	}
	public void  setEmail(String email) {
		this.email = email;
	}
	
	public String getDepartment() {
		return department;
	}
	public void  setDepartment(String department) {
		this.department = department;
	}
	
	
	public Double getGpa() {
		return gpa;
	}
	public void  setGpa(Double gpa) {
		this.gpa = gpa;
	}
	
	
	public Boolean getActive() {
		return active;
	}
	public void  setActive(Boolean active) {
		this.active = active;
	}
	
	
	
	public LocalDate getErollmentDate() {
		return erollmentDate;
	}
	public void  setErollmentDate(LocalDate erollmentDate) {
		this.erollmentDate = erollmentDate;
	}
}
