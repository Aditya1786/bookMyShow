package com.aditya.bookMyShow.response.dtoMapper;

import com.aditya.bookMyShow.model.booking.Booking;
import com.aditya.bookMyShow.model.seat.Seat;
import com.aditya.bookMyShow.payment.acknowledgement.PaymentAcknowledgement;
import com.aditya.bookMyShow.response.dto.BookingDTO;
import com.aditya.bookMyShow.response.dto.ConfirmBookingDTO;
import com.aditya.bookMyShow.response.dto.ShowDTO;

public class BookingDTOMapper {
    public static BookingDTO toBookingDTO(Booking booking) {
        return new BookingDTO(
                booking.getId(),
                booking.getBookedSeats().stream().map(Seat::getId).toList(),
                ShowDTOMapper.toShowDTO(booking.getShow()),
                MovieDTOMapper.toMovieDTO(booking.getShow().getMovie()),
                booking.getAmount(),
                booking.getStatus()
        );
    }

    public static ConfirmBookingDTO toConfirmBookingDTO(Booking booking, PaymentAcknowledgement paymentAcknowledgement) {
        return new ConfirmBookingDTO(
                toBookingDTO(booking),
                paymentAcknowledgement
        );
    }
}
