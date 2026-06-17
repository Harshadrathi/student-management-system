package com.ycceB1SMS.India.repository;

//We will get some predefined keys from JpaRepository.......i.e
//we want some predefined methods from JpaRepository
//Database function -->>  insert,fetch, update, delete.
//This import are use in spring data JPA and spring boot for 
//creating the repository layer.
//Repository are used to perform database operation like,
//Save, update, create fetch all, without writing sql queries manually.
//So we simply extend JpaRepository.
//Student --->> Entity Class (Key)
//Integer --->> Data type of primary key(ID).
//What we get automatically ??
//      Method                  Use
//      Save()               Insert/update
//      findAll()            Fetch all records
//      findById()           fetch record by ID.
//      deleteById()         Delete record " ".
//      count()              count Records.

import org.springframework.data.jpa.repository.JpaRepository;


import org.springframework.stereotype.Repository;

import com.ycceB1SMS.India.entity.Student;


//@Repository is an annotation used to mark a class interface as
//           Repository layer component.
//it tells spring, "This class handle database operations."
//what does spring ?
// -->> *detects repository during components scanning.
//      *Creates bean automatically.
//      *Manages database exceptions.
@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> 
{

	
}
