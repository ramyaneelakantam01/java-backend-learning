package com.coders.bootdatajpa.controller;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.coders.bootdatajpa.model.Student;
import com.coders.bootdatajpa.service.StudentService;


@RestController
@RequestMapping("/student")
public class StudentController {
	@Autowired
	StudentService service;
	
	@GetMapping("/")
	public List<Student> getAllStudents(){
		return service.displayAllStudents() ;	
	}
	@PostMapping("/")
	public Student addStudent(@RequestBody Student s) {
		return service.addStudent(s);	
	}
	@GetMapping("/{id}")
	public Optional<Student> getstudent(@PathVariable int id) {
		return service.getstudent(id);
	}
	@PatchMapping("/")
	public String updateStudent(@RequestParam("id") int id,@RequestParam("name") String name) {
		return service.updateStudent(id,name);
	}
	@DeleteMapping("/")
	public String deleteStudent(@RequestParam("id") int  id) {
		 return service.deletStudent(id);
	}
	@PutMapping("/")
	public Student updatingStudent(@RequestBody Student student) {
		return service.updatingStudent(student);
	}
	@GetMapping("/course")
	public List<Student> getByCourse(@RequestParam String course){
		return service.getstudentbycourse(course);
	}
	@GetMapping("/marks")
	public List<Student> getbymarks(@RequestParam int marks){
		return service.getstudentsbtmarks(marks);	
	}
	@GetMapping("/count")
	public Integer getStudentsCount() {
		return service.getStudentsCount();
	}
	@GetMapping("/name/{name}")
	public List<Student> getStudentByname(@PathVariable String name){
		return service.getStudentByname(name);
	}
}
