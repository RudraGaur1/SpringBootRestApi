package com.rudra.restapi.binding;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Customer {
	private String name;
	private String gender;
	private String email;
	
	public String getName() {
		return name;
	}
	
	public void setName(String Name) {
		this.name=Name;
	}
	
	public String getGender(){
		return gender;
	}
	
	public void setGender(String gender){
		this.gender=gender;
	}
	
	public String getEmail(){
		return email;
	}
	
	public void setEmail(String email) {
		this.email=email;
	}
	
	
	public String toString() {
		return "Customer Name is: "+name+" Gender is: "+ gender+" Email is: "+ email;
	}

}
