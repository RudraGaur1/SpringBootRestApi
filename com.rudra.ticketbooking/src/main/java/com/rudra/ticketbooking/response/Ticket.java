package com.rudra.ticketbooking.response;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Ticket {
	
	private Integer ticketnum;
	private String from;
	private String to;
	private String trainnum;
	private String tcost;
	private String tstatus;
	public Integer getTicketnum() {
		return ticketnum;
	}
	public void setTicketnum(Integer ticketnum) {
		this.ticketnum = ticketnum;
	}
	public String getFrom() {
		return from;
	}
	public void setFrom(String from) {
		this.from = from;
	}
	public String getTo() {
		return to;
	}
	public void setTo(String to) {
		this.to = to;
	}
	public String getTrainnum() {
		return trainnum;
	}
	public void setTrainnum(String trainnum) {
		this.trainnum = trainnum;
	}
	public String getTcost() {
		return tcost;
	}
	public void setTcost(String tcost) {
		this.tcost = tcost;
	}
	public String getTstatus() {
		return tstatus;
	}
	public void setTstatus(String tstatus) {
		this.tstatus = tstatus;
	}
	@Override
	public String toString() {
		return "Ticket [ticketnum=" + ticketnum + ", from=" + from + ", to=" + to + ", trainnum=" + trainnum
				+ ", tcost=" + tcost + ", tstatus=" + tstatus + "]";
	}
	
	
	

}
