package com.coders.bootdatajpa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.coders.bootdatajpa.model.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student,Integer>{
	List<Student> getByCourse(String course);
	List<Student> getByMarksGreaterThan(Integer a);
	//JPQl
	@Query("SELECT COUNT(s) FROM Student s")
	Integer countStudents();
	//native query
	@Query(value = "SELECT * FROM student WHERE name = :name", nativeQuery = true)
	List<Student> findStudentByName(@Param("name") String name);

}
