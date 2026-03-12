package com.coders.bootdatajpa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coders.bootdatajpa.model.Student;
import com.coders.bootdatajpa.repository.StudentRepo;
@Service
public class StudentService {

	@Autowired
	StudentRepo repo;
	public List<Student> displayAllStudents() {	
		return repo.findAll();
	}
	public Student addStudent(Student s) {
		repo.save(s);
		return s;
	}
	public Optional<Student> getstudent(int id) {
		
		return repo.findById(id);
	}
	public String updateStudent(int id, String name) {

	    Student student = repo.findById(id).orElse(null);

	    if (student != null) {
	        student.setName(name);
	        repo.save(student);
	        return "Student Updated Successfully";
	    }

	    return "Student Not Found";
	}
	public String deletStudent(int id) {

	    Student student = repo.findById(id).orElse(null);

	    if (student != null) {
	        
	        repo.deleteById(id);
	        return "Student deleted Successfully";
	    }

	    return "Student Not Found";
	}
	public Student updatingStudent(Student student) {
		return repo.save(student);
		
	}
	public List<Student> getstudentbycourse(String course) {
	
		return repo.getByCourse(course);
	}
	public List<Student> getstudentsbtmarks(int marks) {
		
		return repo.getByMarksGreaterThan(marks);
	}
	public Integer getStudentsCount() {
		
		return repo.countStudents();
	}
	public List<Student> getStudentByname(String name) {
		
		return repo.findStudentByName(name);
	}
	

}
