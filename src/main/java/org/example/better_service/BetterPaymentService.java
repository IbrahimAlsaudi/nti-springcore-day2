package org.example.better_service;

import org.example.annotation.BetterPayment;

@BetterPayment
public class BetterPaymentService {
    public BetterPaymentService() {
        System.out.println("INSIDE BetterPaymentService CONSTRUCTOR");
    }

    public void pay() {
        System.out.println("PAYING FROM BetterPaymentService");
    }
}
