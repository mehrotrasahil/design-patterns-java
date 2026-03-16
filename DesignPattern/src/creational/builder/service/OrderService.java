package creational.builder.service;

import java.util.List;

import creational.builder.model.Order;
import creational.builder.model.OrderBuilder;
import creational.builder.model.OrderItem;

public class OrderService {

    public Order creatOrder(String OrderId, String customerId, List<OrderItem> item) {

        Order order = new OrderBuilder(OrderId, customerId, null)
                .shippingAddress("E-378 Beta 1")
                .discount(10.00)
                .deliveryInstructions("Leave at the door")
                .build();

        return order;
    }
}
