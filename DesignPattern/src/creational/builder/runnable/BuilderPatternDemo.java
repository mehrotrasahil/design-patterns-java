package creational.builder.runnable;

import java.util.Arrays;
import java.util.List;

import creational.builder.model.Order;
import creational.builder.model.OrderBuilder;
import creational.builder.model.OrderItem;

public class BuilderPatternDemo {

    public static void main(String[] args) {
        List<OrderItem> items = Arrays.asList(new OrderItem("Laptop", 1),
                new OrderItem("Monitor", 2));

        Order order = new OrderBuilder("57312", "User86452834", items)
                .shippingAddress("Noida")
                .giftWrap(true)
                .discount(5.00)
                .deliveryInstructions("Call before delivery")
                .build();

        order.printOrderSummary();
    }
}
