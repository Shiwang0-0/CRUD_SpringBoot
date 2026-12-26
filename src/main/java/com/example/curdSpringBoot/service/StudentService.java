package com.example.curdSpringBoot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.curdSpringBoot.repository.StudentRepository;
import com.example.curdSpringBoot.entity.Student;
@Service
public class StudentService {
	
	 private StudentRepository studentRepository;

	  public StudentService(StudentRepository studentRepository) {
	       this.studentRepository = studentRepository;
	   }

	
		public Student createStudent(Student student) {
			return studentRepository.save(student);
		}
		
		public Student getStudent(int id) {
			Optional<Student> student = studentRepository.findById(id);
			if(student.isPresent()) {
				return student.get();
			}
			return null;
		}
		
		public List<Student> getAllStudents(){
			List<Student> students = studentRepository.findAll();
			
			return students;
		}
		
		public Student updateStudent(Student studentReq) {
			Optional<Student> exisitingStudent = studentRepository.findById(studentReq.getId());
			if(exisitingStudent.isEmpty()) {
				return null;
			}
			
			Student studentToUpdate = exisitingStudent.get();
			studentToUpdate.setEmail(studentReq.getEmail());
			
			return studentRepository.save(studentToUpdate);
		}
		
		public Boolean deleteStudent (int id) {
			Boolean doesStudentExist = studentRepository.existsById(id);
			if(!doesStudentExist) {
				return false;
			}
			
			studentRepository.deleteById(id);
			return true;
		}
		
}
