package com.example.PaymentService.Services;


import com.example.PaymentService.paymentGateways.PaymentGateway;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private PaymentGateway paymentGateway;
    public PaymentService(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }
    public String initiatePayment(String email, String phoneNumber, Long amount, String orderId) {
        /*
        1.call order Service
        2.get order details
        3.Verify amount
        4.call pg to generate link
        5.return paymentLink
        6. we are using one payment gate way so we are using the Adapter design pattern
         */
        return paymentGateway.generatePaymentLink(email,phoneNumber,amount,orderId);


    }
}
