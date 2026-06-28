package com.rudra.springboot;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller							//this is spring mvc controller
public class HelloController {
	
	@RequestMapping(value="/myhello",method=RequestMethod.GET)	
	@ResponseBody
	/*earlier we use to get the request from url/jsp and we use to hit the action name here for the value
	 * but here we dont have something like that now we have to define a URL and its method type(get/post) and browser supports  
	 * get method only and not others.
	 */
	
	public String getMessage1() {		// this is a simple method which will return something
		System.out.println("Hello Controller Get Message 1......");
		String msg="Hello Rudra I am Spring Controllet at JTC";
		return msg;
		 
		
	}
	
	@RequestMapping(value="/myhello/{name}",method=RequestMethod.GET)	
	@ResponseBody
	public String getMessage2(@PathVariable String name) {		// this is a simple method which will return something
		System.out.println("Hello Controller Get Message 2......");
		String msg="Hello I am Spring Controller 2 at JTC\t:" + name;
		return msg;
		 
		
	}
	
	@RequestMapping(value="/myhello/name/{name}",method=RequestMethod.GET,produces={"application/json"})	
	/*xml means we are specifying the way in which we want the msg to be in like in XML/Json etc, now the dispatcher servlet will marshall
	 *the data in that format 
	 * 
	 */
	
	@ResponseBody
	public Hello getMessage3(@PathVariable String name) {		// this is a simple method which will return something
		System.out.println("Hello Controller Get Message 3......");
		//String msg="Hello I am Spring Controller 3 at JTC\t:" + name;
		
		Hello h1=new Hello(101,name,"Delhi");
		return h1;			//DS will receive it and it will convert it into given format
		 
		
	}
	
	

}


