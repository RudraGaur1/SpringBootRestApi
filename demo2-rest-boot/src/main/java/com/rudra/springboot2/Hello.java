package com.rudra.springboot2;

import javax.xml.bind.annotation.XmlRootElement;


@XmlRootElement				//this is used to convert this to XML
public class Hello {
	int id;
	String name;
	String city;
	Hello(){
		System.out.println("Hello()");
	}
	
	Hello(int id,String name,String city){
		this.id=id;
		this.name=name;
		this.city=city;
	}

	@Override
	public String toString() {
		return "Hello [id=" + id + ", name=" + name + ", city=" + city + "]";
	}
	
	
}
