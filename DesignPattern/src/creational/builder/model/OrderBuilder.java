package creational.builder.model;

import java.util.List;

public class OrderBuilder {
    String orderId;
    String customerId;
    List<OrderItem> item;
    String shippingAddress;
    boolean giftWrap;
    double discount;
    String deliveryInstructions;

    public OrderBuilder(String orderId, String customerId, List<OrderItem> item) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.item = item;
    }

    public OrderBuilder shippingAddress(String addresss) {
        this.shippingAddress = addresss;
        return this;
    }

    public OrderBuilder giftWrap(boolean isGiftWrap) {
        this.giftWrap = isGiftWrap;
        return this;
    }

    public OrderBuilder discount(double discount) {
        this.discount = discount;
        return this;
    }

    public OrderBuilder deliveryInstructions(String instruction) {
        this.deliveryInstructions = instruction;
        return this;
    }

    public Order build() {
        return new Order(this);
    }
}
