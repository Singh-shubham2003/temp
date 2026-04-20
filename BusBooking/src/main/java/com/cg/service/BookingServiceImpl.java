package com.cg.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.dto.BookingRequest;
import com.cg.dto.PassengerDTO;
import com.cg.entity.BusBooking;
import com.cg.entity.Customer;
import com.cg.entity.Passenger;
import com.cg.entity.RouteSchedule;
import com.cg.exceptions.ResourceNotFoundException;
import com.cg.exceptions.SeatNotAvailableException;
import com.cg.repository.BookingRepository;
import com.cg.repository.CustomerRepository;
import com.cg.repository.PassengerRepository;
import com.cg.repository.ScheduleRepository;
import com.cg.service.BookingService;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ScheduleRepository scheduleRepository;

    @Autowired
    private PassengerRepository passengerRepository;

    @Override
    public String bookTicket(BookingRequest request) {

    	RouteSchedule schedule = scheduleRepository.findById(request.getScheduleId())
    	        .orElseThrow(() -> new ResourceNotFoundException("Schedule not found"));
    	
    	Customer customer = customerRepository.findById(request.getCustId())
    	        .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        int seatsRequested = request.getPassengers().size();

        if (schedule.getAvlSeats() < seatsRequested) {
            throw new SeatNotAvailableException("Seats not available");
        }

        schedule.setAvlSeats(schedule.getAvlSeats() - seatsRequested);

        BusBooking booking = new BusBooking();
        booking.setCustomer(customer);
        booking.setSchedule(schedule);
        booking.setBookingDt(LocalDate.now());
        booking.setBookingStatus("CONFIRMED");

        List<Passenger> passengerList = new ArrayList<>();

        int seatStart = schedule.getTotSeats() - schedule.getAvlSeats();

        for (PassengerDTO dto : request.getPassengers()) {

            Passenger p = new Passenger();
            p.setPassengerName(dto.getName());
            p.setPassengerAge(dto.getAge());
            p.setSeatNo(seatStart++);
            p.setBooking(booking);

            passengerList.add(p);
        }

        booking.setPassengers(passengerList);

        bookingRepository.save(booking);

        return "Booking Successful. Booking ID: " + booking.getId();
    }

    @Override
    public String cancelBooking(int bookingId) {

        BusBooking booking = bookingRepository.findById(bookingId).get();

        RouteSchedule schedule = booking.getSchedule();

        int seats = booking.getPassengers().size();

        schedule.setAvlSeats(schedule.getAvlSeats() + seats);

        booking.setBookingStatus("CANCELLED");

        bookingRepository.save(booking);

        return "Booking Cancelled";
    }
    @Override
    public List<BusBooking> getAllBookings() {
        return bookingRepository.findAll();
    }
    @Override
    public List<BusBooking> getBookingsByCustomer(int id) {
        return bookingRepository.findByCustomerCustId(id);
    }
}
