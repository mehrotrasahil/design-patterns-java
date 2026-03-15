# Factory Method Design Pattern

## Overview

The **Factory Method Pattern** is a **Creational Design Pattern** that provides an interface for creating objects in a superclass but allows subclasses or factories to decide **which class to instantiate**.

Instead of directly creating objects using the `new` keyword, object creation logic is delegated to a **factory method**.

This pattern promotes **loose coupling**, **better scalability**, and **cleaner code organization**, which are extremely important in **large-scale backend systems and microservices architectures**.

---

# 1. What is Factory Method Design Pattern?

The **Factory Method Pattern** defines a method for creating objects but allows subclasses or specialized factories to decide **which specific object to create**.

In simple terms:

Instead of writing:

```
Notification notification = new EmailNotification();
```

We write:

```
Notification notification = notificationFactory.createNotification("EMAIL");
```

Here the **factory handles the object creation logic**.

### Key Idea

Move the object creation logic into a **dedicated factory class** so that the client code does not depend on concrete classes.

---

# 2. Why Do We Need Factory Pattern?

Direct object creation causes several problems in large applications.

Example without Factory Pattern:

```
if(type.equals("EMAIL")) {
    notification = new EmailNotification();
}
else if(type.equals("SMS")) {
    notification = new SMSNotification();
}
else if(type.equals("PUSH")) {
    notification = new PushNotification();
}
```

Problems:

• Tight coupling between client and concrete classes
• Difficult to extend when adding new implementations
• Violates **Open/Closed Principle**
• Code duplication across services

Factory Pattern solves these problems by:

• Centralizing object creation
• Reducing coupling between classes
• Making systems easier to extend
• Improving maintainability

In enterprise applications, object creation may involve:

• complex configuration
• dependency initialization
• environment-based selection

Factories help encapsulate this complexity.

---

# 3. Real World Example

### Notification Service in Microservices

Modern backend systems send notifications through multiple channels:

• Email
• SMS
• Push Notifications
• Slack / Teams alerts

Instead of every service knowing **how to create each notification type**, a **NotificationFactory** decides which notification implementation to create.

Architecture:

```
Client
   ↓
NotificationService
   ↓
NotificationFactory
   ↓
Concrete Notification Implementations
```

Example implementations:

```
EmailNotification
SMSNotification
PushNotification
SlackNotification
```

Real companies use similar patterns for:

• Order notifications
• OTP delivery
• System monitoring alerts
• Payment confirmations

---

# 4. Implementation in Java

### Step 1 — Product Interface

Define the common behavior.

```
public interface Notification {

    void send(String recipient, String message);

}
```

---

### Step 2 — Concrete Implementations

Example:

```
public class EmailNotification implements Notification {

    @Override
    public void send(String recipient, String message) {
        System.out.println("Sending EMAIL to " + recipient);
    }

}
```

```
public class SMSNotification implements Notification {

    @Override
    public void send(String recipient, String message) {
        System.out.println("Sending SMS to " + recipient);
    }

}
```

---

### Step 3 — Factory Interface

```
public interface NotificationFactory {

    Notification createNotification(String type);

}
```

---

### Step 4 — Factory Implementation

```
public class NotificationFactoryImpl implements NotificationFactory {

    @Override
    public Notification createNotification(String type) {

        switch(type.toLowerCase()) {

            case "email":
                return new EmailNotification();

            case "sms":
                return new SMSNotification();

            case "push":
                return new PushNotification();

            default:
                throw new IllegalArgumentException("Invalid type");
        }
    }
}
```

---

### Step 5 — Client Usage

```
NotificationFactory factory = new NotificationFactoryImpl();

Notification notification = factory.createNotification("email");

notification.send("user@example.com", "Order shipped");
```

The client does **not know which concrete class is being instantiated**.

---

# 5. Thread Safety Considerations

The Factory Method Pattern itself **does not introduce thread safety problems**.

However, thread safety depends on how the factory is implemented.

### Stateless Factory

If the factory only creates objects and does not store shared state, it is **naturally thread-safe**.

Example:

```
public Notification createNotification(String type)
```

Each call creates a **new object**.

No shared data → thread safe.

---

### Stateful Factory

If the factory maintains shared resources (for example caching objects), synchronization may be required.

Example problems:

• shared object pools
• cached instances
• mutable shared state

In such cases we must use:

• synchronization
• concurrent collections
• thread-safe design

---

# 6. Pros and Cons

## Advantages

### 1. Loose Coupling

Client code does not depend on concrete classes.

### 2. Open/Closed Principle

New implementations can be added without modifying existing client code.

### 3. Encapsulation of Object Creation

Complex object creation logic stays inside the factory.

### 4. Improves Maintainability

Centralized creation logic makes code easier to maintain.

---

## Disadvantages

### 1. Increased Complexity

Introduces additional classes and abstraction.

### 2. More Code

Small projects may not benefit from this pattern.

### 3. Overengineering Risk

Using factory where simple `new` would suffice can make code unnecessarily complex.

---

# 7. Common Interview Questions

### What problem does Factory Method solve?

It separates **object creation logic** from **business logic**, reducing coupling.

---

### What is the difference between Factory and Abstract Factory?

Factory Method creates **one product type**.

Example:

```
NotificationFactory → Email, SMS, Push
```

Abstract Factory creates **families of related objects**.

Example:

```
PaymentFactory
   → StripePayment
   → StripeRefund
```

---

### Where is Factory Pattern used in Java or Spring?

Examples:

• `LoggerFactory` in logging frameworks
• `BeanFactory` in Spring
• `Calendar.getInstance()` in Java
• `DriverManager.getConnection()` in JDBC

---

### When should you use Factory Method?

Use it when:

• object creation logic is complex
• system supports multiple implementations
• classes should not depend on concrete implementations
• system needs to follow **Open/Closed Principle**

---

### When should you avoid Factory Pattern?

Avoid when:

• object creation is simple
• there is only one implementation
• abstraction adds unnecessary complexity

---

# Summary

The Factory Method Pattern is a powerful design pattern used to **decouple object creation from business logic**.

It is widely used in **enterprise applications, frameworks, and microservices architectures** to build **scalable and maintainable systems**.

Understanding this pattern is essential for designing flexible backend systems and is frequently asked in **Java and system design interviews**.
