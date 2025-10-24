package com.aditya.bookMyShow.payment.strategyImpl;

import com.aditya.bookMyShow.model.booking.Booking;
import com.aditya.bookMyShow.payment.acknowledgement.PaymentAcknowledgement;
import com.aditya.bookMyShow.payment.strategy.PaymentStrategy;

public class CardPayment implements PaymentStrategy {

  @Override
  public PaymentAcknowledgement pay(Booking booking) {
    return new PaymentAcknowledgement(
            "Paid through Card",
            true
    );
  }
}
