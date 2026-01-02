package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Customer c1 = new Customer("Rahim",true,10);
        OrderService os = new OrderService();
        FeedbackService feedbackService = new FeedbackService();
        Order myorder = os.processNewOrder(c1,OrderCategory.PRIORITY,500.0);
        Driver d1 = new Driver("Abeer","A56785");
        KitchenService ks = new KitchenService();
        DeliveryService ds = new DeliveryService();
        System.out.println("---Order Placed---");
        System.out.println("Order ID : " + myorder.getOrderId()+ "| Queue: " + myorder.getQueueposition());
        System.out.println("Bill amount: " +  myorder.getBillAmount());

        //--Kitchen Part
        ks.prepareOrder(myorder);
        System.out.println("--Kitchen Status--");
        System.out.println("Chefs: " + myorder.getAssignedChef()+ " | Estimate: " + myorder.getEstimatedTime()+ " mins");

        //--Delivery Assignment
        ds.assignDelivery(myorder,d1);
        ds.driverCheckout(myorder,d1,"A56785");
        feedbackService.submitFeedback(myorder,5,"The Priority delivery was super fast! ");




                //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

    }
}
