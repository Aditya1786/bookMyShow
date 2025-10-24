package com.aditya.bookMyShow.payment.strategy;

import com.aditya.bookMyShow.model.booking.Booking;
import com.aditya.bookMyShow.payment.acknowledgement.PaymentAcknowledgement;

public interface PaymentStrategy {
  public PaymentAcknowledgement pay(Booking booking);
}
