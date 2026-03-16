package creational.builder.model;

import java.util.List;

public class Order {
    private final String orderId;
    private final String customerId;
    private final List<OrderItem> items;
    private final String shippingAddress;
    private final boolean giftWrap;
    private final double discount;
    private final String deliveryInstructions;

    public Order(OrderBuilder builder) {
        this.orderId = builder.orderId;
        this.customerId = builder.customerId;
        this.items = builder.item;
        this.shippingAddress = builder.shippingAddress;
        this.giftWrap = builder.giftWrap;
        this.discount = builder.discount;
        this.deliveryInstructions = builder.deliveryInstructions;
    }

    public void printOrderSummary() {

        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customerId);
        System.out.println("Items: " + items);
        System.out.println("Shipping Address: " + shippingAddress);
        System.out.println("Gift Wrap: " + giftWrap);
        System.out.println("Discount: " + discount);
        System.out.println("Delivery Instructions: " + deliveryInstructions);
    }
}
