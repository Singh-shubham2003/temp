package com.cg.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "route_schedule")
public class RouteSchedule {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "route_id")
    private BusRoute route;
    private String departureTime;
    private LocalDate scheduleDt;
    private int avlSeats;
    private int totSeats;
    private String schStatus;
    
    public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public BusRoute getRoute() {
		return route;
	}
	public void setRoute(BusRoute route) {
		this.route = route;
	}
	public String getDepartureTime() {
		return departureTime;
	}
	public void setDepartureTime(String departureTime) {
		this.departureTime = departureTime;
	}
	public LocalDate getScheduleDt() {
		return scheduleDt;
	}
	public void setScheduleDt(LocalDate scheduleDt) {
		this.scheduleDt = scheduleDt;
	}
	public int getAvlSeats() {
		return avlSeats;
	}
	public void setAvlSeats(int avlSeats) {
		this.avlSeats = avlSeats;
	}
	public int getTotSeats() {
		return totSeats;
	}
	public void setTotSeats(int totSeats) {
		this.totSeats = totSeats;
	}
	public String getSchStatus() {
		return schStatus;
	}
	public void setSchStatus(String schStatus) {
		this.schStatus = schStatus;
	}
	
}
