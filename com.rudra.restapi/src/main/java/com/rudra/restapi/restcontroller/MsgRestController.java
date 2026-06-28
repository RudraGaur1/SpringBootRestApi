package com.rudra.restapi.restcontroller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;




@RestController
public class MsgRestController {
	
	public MsgRestController() {
		System.out.println("MsgContorller:: Controller");
	}
	
	@GetMapping("/welcome")
	public ResponseEntity<String> getWelcomeMsg(){		//ResponseEntity is a object which represents response body and Status which we want to sent to the client machine
														//ResponseEntity is optional and if we want to send custom status code then we use this.
		String msg="Welcome to Rest Api";
		return new ResponseEntity<>(msg, HttpStatus.OK);
	}
	
	@GetMapping("/greet")
	public String getGreetMsg(){				//this will send default status 200
		String msg="Hi Greetings from Rudra";
		return msg;
	}
}
