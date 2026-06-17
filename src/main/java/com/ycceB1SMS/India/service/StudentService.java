package com.ycceB1SMS.India.service;

import java.util.List;
import com.ycceB1SMS.India.entity.Student;

public interface StudentService //Model (MVC).
{
	public List<Student> getAllStudents(); //Used define method (Own).
	public Student saveStudent( Student student);
	
	public Student getById(int id);
	
	void deleteStudentById(int id);
}

/*
 * Q) Why in SPRING MVC .....we created interface for model and repository ?
 *   -->> We have to follow an imp OOPs principle.
 *       
 *       1) Loose  Coupling
 *       :-> Controller depends om interface, not implementation.
 *       
 *       2) Multiple Implementation possible
 *       :-> You can create many implementation of same interface.
 *       
 *       3) Easier Testing
 *       :-> interface help during unit testing 
 *           interface used heavily in spring testing.
 *           
 *       4) Spring uses dependency injection
 *       :-> Spring prefers interfaces bcz it created the proxy objects dynamically.
 *           so, spring works efficiently with interface and proxies.
 *           
 *       5) Better architecture
 *       :-> Spring applications commonly follow layered architecture.
 *       
 *    Layer                      Interface                    Implementation
 *    1)Service                     StudentService               StudentServiceImpl
 *    2)Repository                  Student Repository           Spring provides implementation           
 *           
 *           
 *         
 *            
 *            
 *            
 *            
 *  
 * 
*/