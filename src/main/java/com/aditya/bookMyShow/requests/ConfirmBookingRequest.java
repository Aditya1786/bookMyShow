package com.aditya.bookMyShow.requests;

import com.aditya.bookMyShow.payment.PaymentType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ConfirmBookingRequest {
    private String bookingId;
    private PaymentType paymentType;
}
