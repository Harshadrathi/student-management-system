package com.ycceB1SMS.India;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class IndiaApplication {

	public static void main(String[] args) {
		SpringApplication.run(IndiaApplication.class, args);
	}

}


//	<form th:action="@{/students}"th:object=${student} method="post">
//		<div class="form-group">
//			<label>Student First Name</label>
//			<input type="text"
//				   name="firstName"
//				   id="firstName"
//				   placeholder="Enter First Name">
//		</div>
//		
//		<div class="form-group">
//			<label>Student Last Name</label>
//			<input type="text"
//				   name="lastName"
//				   id="lastName"
//				   placeholder="Enter last Name">
//		</div>
//		
//		<div class="form-group">
//			<label>Student Email</label>
//			<input type="text"
//				   name="email"
//				   id="email"
//				   placeholder="Enter email">
//		</div>
//		
//		<div class="box-footer">
//			<button type="submit"
//					class="btn btn-primary">Submit</button>
//		</div>
//	</form>
