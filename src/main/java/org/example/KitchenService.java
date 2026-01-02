package org.example;

public class KitchenService {
    public void prepareOrder(Order order) {
        if(order.orderCategory== OrderCategory.PRIORITY) {
            order.setAssignedChef("Chef Rahim and Karim are working");
            order.setEstimatedTime(15);
        }else {
            System.out.println("Chef Ananta and Jayed are working");
            order.setEstimatedTime(40) ;
        }
    }
}
