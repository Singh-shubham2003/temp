package com.cg.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cg.entity.BusBooking;

public interface BookingRepository extends JpaRepository<BusBooking, Integer>{
	List<BusBooking> findByCustomerCustId(int custId);
}
