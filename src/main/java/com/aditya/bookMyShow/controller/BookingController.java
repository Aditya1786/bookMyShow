package com.aditya.bookMyShow.controller;

import com.aditya.bookMyShow.model.booking.Booking;
import com.aditya.bookMyShow.requests.BookingRequest;
import com.aditya.bookMyShow.requests.ConfirmBookingRequest;
import com.aditya.bookMyShow.response.dto.BookingDTO;
import com.aditya.bookMyShow.response.dto.ConfirmBookingDTO;
import com.aditya.bookMyShow.response.dtoMapper.BookingDTOMapper;
import com.aditya.bookMyShow.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/booking/api")
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/create")
    public ResponseEntity<BookingDTO> createBooking(@RequestBody BookingRequest bookingRequest) {
        Booking booking = bookingService.createBooking(bookingRequest.getSelectedSeats(), bookingRequest.getShowId());
        return ResponseEntity.ok(BookingDTOMapper.toBookingDTO(booking));
    }

    @PostMapping("/confirm")
    public ResponseEntity<ConfirmBookingDTO> confirmBooking(@RequestBody ConfirmBookingRequest confirmBookingRequest) {
        return ResponseEntity.ok(bookingService.confirmBooking(confirmBookingRequest));
    }


}
