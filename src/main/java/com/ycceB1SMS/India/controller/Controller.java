package com.ycceB1SMS.India.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.ycceB1SMS.India.entity.Student;
import com.ycceB1SMS.India.service.StudentService;

import org.springframework.ui.Model;

@org.springframework.stereotype.Controller
public class Controller 
{
	@Autowired
	StudentService service;
	
	@GetMapping("students/delete/{id}")
	public String deleteStudent(@PathVariable int id)
	{
		service.deleteStudentById(id);
		return "redirect:/students";
	}
	
	@PostMapping("students/edit/{id}")
	public String updateStudent(@PathVariable int id,
			                    @ModelAttribute("student") Student student)
	{
		Student existingStudent = service.getById(id);
		
		existingStudent.setFirstName(student.getFirstName());
		existingStudent.setLastName(student.getLastName());
		existingStudent.setEmail(student.getEmail());
		
		service.saveStudent(existingStudent);
		return "redirect:/students";
	}
	
	
	@GetMapping("students/edit/{id}")
	public String editStudentForm(@PathVariable int id, Model model)
	{
		model.addAttribute("student", service.getById(id));
		return "edit-student"; //This is the html file.
	}
	
	
	
	@PostMapping("/students")
	public String saveStudent(@ModelAttribute("student") Student student ) 
	{
		service.saveStudent(student);
		return "redirect:/students";
	}
	
	@GetMapping("students/new")
	public String createStudentForm(Model model) 
	{
		//To hold the new student object 
		Student student = new Student();
		model.addAttribute("student",student);
		//This is HTML file
		//create.student.html
		return "create-student";
	}
	
	@GetMapping("/students")
	public String getAllStudents(Model model)
	{
		model.addAttribute("students",service.getAllStudents());
		return "students"; //This is students.html file (VIEW).
	}
	
	@GetMapping("/home")
	public String home()
	{
		//this is not a home msg, 
		//this one id html view....i.e, home.html file
		return "home";
	}
}

/*
* @org.springframework.stereotype.Controller
* -->> @Controller is used to handle the request which is coming
*      from the server.
*      But, this is not able to handle REST API for that we have
*      RestController.
* 
*       
* @import org.springframework.web.bind.annotation.GetMapping;
* -->> This line imports @import annotations from spring framework pkg.
*      It is commonly used in spring boot to handle HTTP GET request in
*      web applications and REST APIs.
*      
*      @GetMapping is used to map the url to method for handling 
*      GET request.
*      GET -->> Requesting OT fetching data from the server.
*      
*  ## HTTP method use.
*     
*     Annotations             HTTM Method                 use
*     @GetMapping                 GET                   Fetch Data
*     @PostMapping                POST                  insert data
*     @PutMapping                 PUT                   Update data
*     @DeleteMapping              Delete                Delete data
*     
*
*/