package com.aditya.bookMyShow.response.dto;

import com.aditya.bookMyShow.model.seat.SeatStatus;

public record SeatDTO(String id, String seatType, int price, SeatStatus status) {}
