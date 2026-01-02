package org.example;

public class FeedbackService {
    public void submitFeedback(Order order,int rating,String comments) {
        order.orderStatus = OrderStatus.DELIVERED;
        System.out.println("Order #"+order.orderId + " rated " + rating + " stars: " + comments);

    }
}
