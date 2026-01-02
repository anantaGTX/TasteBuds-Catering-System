package org.example;

public class OrderService {
    private static int orderQueueNumber = 1;
    public Order processNewOrder(Customer customer, OrderCategory category, double baseprice) {
        BillingService b1 = new BillingService();
        double finalbill = b1.calculateFinalBill(customer, baseprice);
        int currPos = orderQueueNumber++;

       return new Order(currPos,currPos,category,finalbill);

    }

}
