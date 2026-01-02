package org.example;

public class BillingService {
    public double calculateFinalBill(Customer customer,double intitalbiil) {
        double discount = 0;
        if(customer.isRegistered) {
            if(customer.orderThisMonth > 5){
                discount = intitalbiil* 0.10;
            }
        }
        return intitalbiil-discount;
    }
}
