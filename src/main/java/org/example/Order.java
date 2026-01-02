package org.example;

public class Order {
    int orderId;
    String assignedChef;
    int queueposition;
    int estimatedTime;
    OrderCategory orderCategory;
    OrderStatus orderStatus;
    double billAmount;
    public Order(int orderId,int queueposition,OrderCategory orderCategory,double billAmount) {
        this.orderId = orderId;
        this.queueposition = queueposition;
        this.orderCategory = orderCategory;
        this.billAmount = billAmount;

    }
    public void setEstimatedTime(int time) {
        this.estimatedTime= time;
    }
    public void setAssignedChef(String chef) {
        this.assignedChef = chef;
    }
    public int getEstimatedTime() {
       return  estimatedTime;
    }

    public double getBillAmount() {
       return billAmount;
    }
    public int getOrderId() {
        return orderId;
    }
    public int getQueueposition() {
        return queueposition;
    }
    public String getAssignedChef() {
        return assignedChef;
    }


}

