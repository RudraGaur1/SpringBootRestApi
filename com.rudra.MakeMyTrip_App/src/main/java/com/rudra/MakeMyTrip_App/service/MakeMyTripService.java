package com.rudra.MakeMyTrip_App.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.rudra.MakeMyTrip_App.request.Pessanger;
import com.rudra.MakeMyTrip_App.response.Ticket;


@Service
public class MakeMyTripService {
	
	@Value("${irctc.endpoint.book_ticket}")				//Value annotation is used to read the data from the properties file
	private String IRCTC_BOOK_TICKET_URL;
	
	@Value("${irctc.endpoint.get_ticket}")
	private String IRCTC_GET_TICKET_URL;
	
	
	public Ticket getTicketInfo(String ticketId) {
		RestTemplate rt= new RestTemplate();
		
		ResponseEntity<Ticket> responseEntity=rt.getForEntity(IRCTC_GET_TICKET_URL,Ticket.class,ticketId);
		 int status=responseEntity.getStatusCodeValue();
		 if(status==200) {
			 Ticket ticket=responseEntity.getBody();
			 return ticket;
		 }
		 return null;
	}
	RestTemplate processTicketBooking(Pessanger pessanger) {
		RestTemplate rt=new RestTemplate();
		//RestTemplate is a Spring class used to consume REST APIs.
		//It allows one Java application to send HTTP requests (GET, POST, PUT, DELETE, etc.)
		//to another application or external service.
		
		ResponseEntity<Ticket> responseEntity=rt.postForEntity(IRCTC_BOOK_TICKET_URL, pessanger, Ticket.class);
		//postForEntity() is a method of RestTemplate used to send an HTTP POST request.
		
		int statusCode=responseEntity.getStatusCodeValue();
		if(statusCode==200) {
			Ticket ticket=responseEntity.getBody();
			return ticket;
		}
		return null;
		
	}

}
