package com.restaurant.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restaurant.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
	   List<Booking> findByUserId(Long userId);
	}
	