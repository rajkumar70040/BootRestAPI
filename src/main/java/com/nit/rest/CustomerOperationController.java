package com.nit.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customer-api")
public class CustomerOperationController {
	
	@GetMapping("/report")
	public ResponseEntity<String> showAllCustomers(){
		System.out.println("CustomerOperationController.showAllCustomers(GET)");
		return new ResponseEntity<String>("select Operation",HttpStatus.OK);
		
	}
	
	@PostMapping("/register")
	public ResponseEntity<String> registerCustomer(){
		System.out.println("CustomerOperationController.registerCustomer(POST)");
		return new ResponseEntity<String>("INSERT Operation",HttpStatus.OK);
		
	}
	
	@PutMapping("/update")
	public ResponseEntity<String> updateCustomer(){
		System.out.println("CustomerOperationController.updateCustomer(PUT)");
		return new ResponseEntity<String>("UPDATE Operation",HttpStatus.OK);
		
	}
	
	@PatchMapping("/updateEmail")
	public ResponseEntity<String> updateCustomerEmail(){
		System.out.println("CustomerOperationController.updateCustomerEmail(PATCH)");
		return new ResponseEntity<String>("Partial UPDATE Operation",HttpStatus.OK);
		
	}
	
	@DeleteMapping("/delete")
	public ResponseEntity<String> deleteCustomer(){
		System.out.println("CustomerOperationController.registerCustomer(DELETE)");
		return new ResponseEntity<String>("DELETE Operation",HttpStatus.OK);
		
	}

}
