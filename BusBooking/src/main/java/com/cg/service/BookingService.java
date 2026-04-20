package com.cg.service;

import java.util.List;

import com.cg.dto.BookingRequest;
import com.cg.entity.BusBooking;

public interface BookingService {

    String bookTicket(BookingRequest request);

    String cancelBooking(int bookingId);

    List<BusBooking> getAllBookings();              

    List<BusBooking> getBookingsByCustomer(int id); 
}