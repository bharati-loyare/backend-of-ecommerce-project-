package com.ecommerce.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.stripe.Stripe;
import com.stripe.model.PaymentIntent;

@Service
public class PaymentService {

    public String processPayment(double amount) {

        Stripe.apiKey="your_stripe_secret";

        Map<String, Object> params = new HashMap<>();
        params.put("amount",(int)(amount*100));
        params.put("currency","usd");

        try{
            PaymentIntent intent = PaymentIntent.create(params);
            return intent.getStatus();
        }catch(Exception e){
            return "FAILED";
        }
    }
}