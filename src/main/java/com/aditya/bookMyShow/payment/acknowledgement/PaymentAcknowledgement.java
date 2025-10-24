package com.aditya.bookMyShow.payment.acknowledgement;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
public class PaymentAcknowledgement {
    private String message;
    private boolean paid;
}
