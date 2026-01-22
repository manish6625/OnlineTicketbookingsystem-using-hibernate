package com.codegnan.entity;

public class Booking {
	
	private int eventid;
	private String name;
	private String destination;
	private String datetime;
	public Booking() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Booking(int eventid, String name, String destination, String datetime) {
		super();
		this.eventid = eventid;
		this.name = name;
		this.destination = destination;
		this.datetime = datetime;
	}
	public int getEventid() {
		return eventid;
	}
	public void setEventid(int eventid) {
		this.eventid = eventid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDestination() {
		return destination;
	}
	public void setDestination(String destination) {
		this.destination = destination;
	}
	public String getDatetime() {
		return datetime;
	}
	public void setDatetime(String datetime) {
		this.datetime = datetime;
	}
	@Override
	public String toString() {
		return "Booking [eventid=" + eventid + ", name=" + name + ", destination=" + destination + ", datetime="
				+ datetime + "]";
	}
	
	

}
