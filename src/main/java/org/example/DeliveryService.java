package org.example;

public class DeliveryService {
    public void assignDelivery (Order order,Driver driver) {
        if(order.orderCategory== OrderCategory.PRIORITY) {
            System.out.println("Priority Delivery: Assigned to " + driver.name + "within 10minutes");
            order.orderStatus = OrderStatus.READY;

        }else {
            System.out.println("Normal Delivery: Assigned to " + driver.name + "based on availabilty");
            order.orderStatus = OrderStatus.READY;

        }
    }
    public void driverCheckout(Order order,Driver driver,String inputLicense){
        if(inputLicense.equals(driver.licenseNumber)) {
            System.out.println("Verificiation Successful ! ");
            order.orderStatus = OrderStatus.DELIVERING;

        }else {
            System.out.println("License Mismatch ! ");
        }
    }
}
