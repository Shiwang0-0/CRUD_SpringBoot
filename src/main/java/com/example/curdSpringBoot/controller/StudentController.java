package com.example.curdSpringBoot.controller;

import java.util.List;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.curdSpringBoot.entity.Student;
import com.example.curdSpringBoot.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/students")
public class StudentController {
	
	private StudentService studentService;
	
	@Autowired
	public StudentController(StudentService studentService) {
		this.studentService = studentService;
	}
	
	@PostMapping
	public ResponseEntity<Student> createStudent(@RequestBody Student student) {
		System.out.println("inside student controller");
		
		Student s = studentService.createStudent(student);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(s);
	}
	
	@GetMapping
	public ResponseEntity<Student> getStudent(@RequestParam int id){
		Student s = studentService.getStudent(id);
		if(s==null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
		}
		
		return ResponseEntity.status(HttpStatus.OK).body(s);
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<Student>> getAllStudent(){
		List<Student> students = studentService.getAllStudents();
		
		if(students.size()==0) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
		}
		return ResponseEntity.status(HttpStatus.OK).body(students);
	}
	
	@PutMapping
	public ResponseEntity<Student> updateStudent(@RequestBody Student student){
		Student s = studentService.updateStudent(student);
		if(s==null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
		}
		return ResponseEntity.status(HttpStatus.OK).body(s);
	}
	
	@DeleteMapping
	public ResponseEntity<Boolean> deleteStudent(@RequestParam int id){
		Boolean isDeleted = studentService.deleteStudent(id);
		if(!isDeleted) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
		}
		return ResponseEntity.status(HttpStatus.OK).body(isDeleted);
			
	}
	
}
