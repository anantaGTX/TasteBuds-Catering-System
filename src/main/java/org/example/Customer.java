package org.example;

public class Customer {
    String name;
    boolean isRegistered;
    int orderThisMonth;
    public Customer(String name, boolean isRegistered,int orderThisMonth) {
        this.name = name;
        this.orderThisMonth = orderThisMonth;
        this.isRegistered = isRegistered;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public boolean isRegistered() {
        return isRegistered;
    }
    public void setRegistered(boolean registered) {
        isRegistered = registered;
    }
    public int getOrderThisMonth() {
        return orderThisMonth;
    }
    public void setOrderThisMonth(int orderThisMonth) {
        this.orderThisMonth = orderThisMonth;
    }

}
