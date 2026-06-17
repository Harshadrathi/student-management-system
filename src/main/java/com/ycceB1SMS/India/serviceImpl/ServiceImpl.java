package com.ycceB1SMS.India.serviceImpl;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ycceB1SMS.India.entity.Student;
import com.ycceB1SMS.India.repository.StudentRepository;
import com.ycceB1SMS.India.service.StudentService;
//This import package is used in spring framework and spring boot for 
//dependency injection(DI).
//It imports @Autowired Annotation.

@Service //bcz in this class, we have to give service to business logic/model.
public class ServiceImpl implements StudentService 
{
	//What is @Autowired ?
	//@Autowired is used to automatically inject an object(bean) into another class.
	//Meaning -->> Spring automatically creates provides the required objects.
	//What happens internally ?
	//1) create object(bean) of StudentRepository & StudentService
	//2) Stores it in spring container
	//3) Automatically injects it into Controller.
	@Autowired
	StudentRepository studentRepo;
	
	@Override
	public List<Student> getAllStudents() 
	{
		List<Student> list = studentRepo.findAll();
		return list;
	}

	@Override
	public Student saveStudent(Student student) {
		return studentRepo.save(student);
	}

	@Override
	public Student getById(int id) {
		return studentRepo.findById(id).get();
	}
	
	@Override
	public void deleteStudentById(int id) {
	    studentRepo.deleteById(id);
	}


}