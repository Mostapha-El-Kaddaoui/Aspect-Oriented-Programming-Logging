package org.example.aspectorientedprogramming.Service;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    public void pay(double amount){
        System.out.println("amount : "+ amount);
    }
}
