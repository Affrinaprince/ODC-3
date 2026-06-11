package com.cts.sprindemo1.SpringDemo.model;

public class HelloWorld {
	 private String message;
	 private int student_id;
	 private String student_name;
	 private String course;
	 
	 public int getStudent_id() {
		return student_id;
	}
	 public void setStudent_id(int student_id) {
		 this.student_id = student_id;
	 }
	 public String getStudent_name() {
		 return student_name;
	 }
	 public void setStudent_name(String student_name) {
		 this.student_name = student_name;
	 }
	 public String getCourse() {
		 return course;
	 }
	 public void setCourse(String course) {
		 this.course = course;
	 }
	   public void setMessage(String message){
	      this.message  = message;
	   }
	   public String getMessage(){
	      return message;
	   }
}
