package com.aditya.bookMyShow.payment;

import com.aditya.bookMyShow.payment.strategy.PaymentStrategy;
import com.aditya.bookMyShow.payment.strategyImpl.CardPayment;
import com.aditya.bookMyShow.payment.strategyImpl.UpiPayment;

public class PaymentFactory {
  public static PaymentStrategy getPaymentStrategy(PaymentType paymentType) {
    return switch (paymentType) {
      case CARD -> new CardPayment();
      case UPI -> new UpiPayment();
      default -> throw new IllegalArgumentException("Invalid payment type");
    };
  }
}
