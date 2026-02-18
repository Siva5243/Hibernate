package klu.com.hibernatedemo;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class Student {
	// attributes
	 @Id
	 private int rollNo;
	 private String name;
	 private int age;
	 private String department;
	 
	 // constructors
	 
	 public Student()
	 {}

	 public Student(int rollNo, String name, int age, String department) {
	  super();
	  this.rollNo = rollNo;
	  this.name = name;
	  this.age = age;
	  this.department = department;
	 }
	 // getters and setters

	 public int getRollNo() {
	  return rollNo;
	 }

	 public void setRollNo(int rollNo) {
	  this.rollNo = rollNo;
	 }

	 public String getName() {
	  return name;
	 }

	 public void setName(String name) {
	  this.name = name;
	 }

	 public int getAge() {
	  return age;
	 }

	 public void setAge(int age) {
	  this.age = age;
	 }

	 public String getDepartment() {
	  return department;
	 }

	 public void setDepartment(String department) {
	  this.department = department;
	 }
	}

