package com.aditya.bookMyShow.response.dto;

import com.aditya.bookMyShow.payment.acknowledgement.PaymentAcknowledgement;

public record ConfirmBookingDTO(
        BookingDTO bookingDTO,
        PaymentAcknowledgement paymentAcknowledgement
) {
}
