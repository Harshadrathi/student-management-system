package com.ycceB1SMS.India.entity;

// @Entity is used to mark the a java class as a database entity 
// It tells hibernate/jpa , "this class should be a mapped toa database
// now students becomes a database entity
import jakarta.persistence.Entity;

//@Table is used to specify the database table name
// without it, hibernate uses the class name as table name
// this maps the class to table 
import jakarta.persistence.Table;

//@Id is used to define a primary key of a table
// here , id become primary key and uniquely identifies each record 
import jakarta.persistence.Id;

//@GeneratedValue issued to generate primary key value automatically 
// now database automatically generates id's like 1,2,3,4,5...........
import jakarta.persistence.GeneratedValue;

//@GenerationType specifies how id should be generated
// use together with @GeneratedValue
//common type 
//IDENTITY --> Auto increment 
// AUTO --> Hibernate chooses strategy
//SEQUENCE --> Uses database sequence
//TABLE --> Uses seprate table for id's
import jakarta.persistence.GenerationType;

//@Column is used to customize  table column details 
// you can define, column name , length , uniqueness , nullability .
import jakarta.persistence.Column;



@Entity
@Table(name = "students")
public class Student 
{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	@Column(name = "first_name")
	private String firstName;
	@Column(name = "last_name")
	private String lastName;
	private String email;
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Student(int id, String firstName, String lastName, String email) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getFirstName() {
		return firstName;
	}


	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}


	public String getLastName() {
		return lastName;
	}


	public void setLastName(String lastName) {
		this.lastName = lastName;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}
	
	

}