package com.rudra.ticketbooking.restcontroller;

import java.util.*;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import com.rudra.ticketbooking.response.Ticket;
import com.rudra.ticketbooking.request.Pessanger;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
public class ErailRestController {
	
	private Map<Integer,Ticket> tickets=new HashMap<>();
	
	@PostMapping(value="/tickets", consumes={"application/xml","application/json"}, produces= {"application/xml","application/json"})
	public Ticket bookTicket(@RequestBody Pessanger passenger) {
		Ticket t=new Ticket();
		Random r= new Random();
		int ticketId=r.nextInt();
		
		t.setTicketnum(ticketId);
		t.setFrom(passenger.getFrom());
		t.setTo(passenger.getTo());
		t.setTrainnum(passenger.getTrainnum());
		t.setTcost("1500.00 INR");
		t.setTstatus("CNF");
		
		tickets.put(ticketId,t);
		
		return t;
	}
	
	@GetMapping(value="tickets/{ticketId}", produces= {"application/xml", "application/json"})
	public Ticket getTicket(@PathVariable Integer ticketId) { 		//PathVariable is used to read the data from the URL 
		
		if(tickets.containsKey(ticketId)) {
			return tickets.get(ticketId);
		}
		
		return null;
	}

}
