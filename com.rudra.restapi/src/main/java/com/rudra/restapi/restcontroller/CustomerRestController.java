package com.rudra.restapi.restcontroller;

import java.net.http.HttpClient;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.rudra.restapi.binding.Customer;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;




@RestController
public class CustomerRestController {
	
	@GetMapping(value = "/customer", produces= {"application/xml","application/json"})
	public Customer getCustomer() {
		Customer c =new Customer();
		c.setName("Rudra");
		c.setGender("Male");
		c.setEmail("rudra.gaur@gmail.com");
		return c;
	}
	
	@PostMapping(value="/customer", consumes= {"application/json","application/xml"}, produces={"text/plain"})
	public ResponseEntity<String> addCustomer(@RequestBody Customer customer){
		System.out.println(customer);
		return new ResponseEntity<>("Customer Added", HttpStatus.CREATED);
	}
}
