package com.rudra.MakeMyTrip_App.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping; 
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.rudra.MakeMyTrip_App.request.Pessanger;
import com.rudra.MakeMyTrip_App.service.MakeMyTripService; 
import com.rudra.MakeMyTrip_App.response.*;
@Controller
public class MakeMyTripController {
	
	@Autowired
	private MakeMyTripService service;
	
	@GetMapping("/")
	public String index() {
		return "index";
	}
	@GetMapping("/searchTicket")
	public String seatchTicket(@RequestParam("ticketId") String ticketId,Model model) {
		System.out.println("TicketId ::"+ticketId);
		
		Ticket ticketInfo=service.getTicketInfo(ticketId);
		model.addAttribute("ticket", ticketInfo);
		return "search";
	}
	
	@PostMapping("/bookTicket")
	public String bookTicket(Pessanger request) {
		Ticket ticketInfo=service.processTicketBooking(request);
		model.addAttribute("ticket", ticketInfo);
		System.out.println(request);
		return "success";
	}

}
