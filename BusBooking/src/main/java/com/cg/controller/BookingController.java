package com.cg.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.cg.dto.BookingRequest;
import com.cg.entity.BusBooking;
import com.cg.service.BookingService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/book")
    public String bookTicket(@RequestBody BookingRequest request) {
        return bookingService.bookTicket(request);
    }

    @GetMapping("/bookings")
    public List<BusBooking> getAllBookings() {
        return bookingService.getAllBookings();  
    }
    @GetMapping("/bookings/customer/{id}")
    public List<BusBooking> getBookingsByCustomer(@PathVariable int id) {
        return bookingService.getBookingsByCustomer(id);
    }
}