package com.cg.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cg.entity.BusBooking;
import com.cg.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {

}
