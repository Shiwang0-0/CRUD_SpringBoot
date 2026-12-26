package com.example.curdSpringBoot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.curdSpringBoot.entity.Student;
// of the student model , the integer parameter should be the primary key
@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

}
