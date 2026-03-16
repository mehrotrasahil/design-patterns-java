# Builder Design Pattern

## Overview

The **Builder Pattern** is a **Creational Design Pattern** used to construct complex objects step by step.
It allows the creation of objects with many optional parameters while keeping the code readable and maintainable.

Instead of creating objects using large constructors, the Builder Pattern separates **object construction from object representation**.

---

# 1. What is Builder Design Pattern?

The Builder Pattern provides a way to construct complex objects step by step using a **builder class**.

Instead of creating objects using constructors with many parameters, we use a builder to set properties incrementally.

Example without builder:

```
new Order(id, customerId, items, address, giftWrap, discount, instructions);
```

This becomes hard to read and maintain.

Builder solves this by using **method chaining**:

```
new OrderBuilder(id, customerId, items)
        .shippingAddress("Delhi")
        .giftWrap(true)
        .discount(10)
        .build();
```

---

# 2. Why Do We Need Builder Pattern?

Large backend systems often deal with **complex objects with many fields**.

Examples:

• HTTP request objects
• Database query objects
• Order objects in e-commerce systems
• Configuration objects in microservices

Problems without Builder Pattern:

• Telescoping constructor problem
• Hard to read code
• Difficult to maintain
• Di
