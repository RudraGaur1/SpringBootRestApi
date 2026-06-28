  package com.rudra.springboot2;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController							//this is REST API controller
public class HelloController {
	
	@GetMapping(value="/myhelloo1")
	public String getMessage1() {		// this is a simple method which will return something
		System.out.println("Hello Rest Controller Get Message 2......");
		String msg="Hello I am Rest Controller Spring at JTC";
		return msg; 
				
	}
	
	@GetMapping(value="/myhelloo1/{name}")
	public String getMessage2(@PathVariable String name) {		// when produces is not used it returns the data is same from in which data is received
		System.out.println("Hello Rest Controller Get Message 2......");
		String msg="Hello I am Rest Controller Spring at JTC and using the path variable in placeholder in String form";
		return msg;
				
	}
	
	@GetMapping(value="/myhelloo1/name/{name}", produces= {"application/json","application/xml"})
	public String getMessage3(@PathVariable String name) {		// when produces is not used it returns the data is same from in which data is received
		System.out.println("Hello Rest Controller Get Message 3......");
		String msg="Hello I am Rest Controller Spring at JTC and using the path variable in placeholder in String form and also using produces here";
		return msg;
				
	}
	
	

}
