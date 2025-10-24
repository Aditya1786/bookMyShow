package com.aditya.bookMyShow.requests;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BookingRequest {
    private String showId;
    private List<String> selectedSeats;
}
