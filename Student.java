package com.coders.bootdatajpa.model;

import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="student")
@Component
public class Student {
	 @Id
	 @GeneratedValue(strategy=GenerationType.IDENTITY)
     private Integer id;
     private String name;
     private String email;
     private String course;
     private Integer marks;
     private Integer age;
     private String loc;
	 public Student(Integer id, String name, String email, String course, Integer marks, Integer age, String loc) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.course = course;
		this.marks = marks;
		this.age = age;
		this.loc = loc;
	 }
	 public Student() {
		super();
	 }
	 public Integer getId() {
		 return id;
	 }
	 public void setId(Integer id) {
		 this.id = id;
	 }
	 public String getName() {
		 return name;
	 }
	 public void setName(String name) {
		 this.name = name;
	 }
	 public String getEmail() {
		 return email;
	 }
	 public void setEmail(String email) {
		 this.email = email;
	 }
	 public String getCourse() {
		 return course;
	 }
	 public void setCourse(String course) {
		 this.course = course;
	 }
	 public Integer getMarks() {
		 return marks;
	 }
	 public void setMarks(Integer marks) {
		 this.marks = marks;
	 }
	 public Integer getAge() {
		 return age;
	 }
	 public void setAge(Integer age) {
		 this.age = age;
	 }
	 public String getLoc() {
		 return loc;
	 }
	 public void setLoc(String loc) {
		 this.loc = loc;
	 }
	 @Override
	 public String toString() {
		return "Student [id=" + id + ", name=" + name + ", email=" + email + ", course=" + course + ", marks=" + marks
				+ ", age=" + age + ", loc=" + loc + "]";
	 }
     
	
}
