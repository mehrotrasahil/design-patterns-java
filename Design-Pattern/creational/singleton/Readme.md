# Singleton Design Pattern

## 1. What is Singleton Pattern

The **Singleton Pattern** is a **Creational Design Pattern** that ensures a class has **only one instance** throughout the entire application and provides a **global access point** to that instance.

In simpler terms:

* Only **one object** of the class can exist.
* The object is **shared across the entire application**.
* The class **controls its own instantiation**.

### Key Characteristics

1. **Private constructor** → prevents external object creation.
2. **Static instance variable** → stores the single instance.
3. **Public static method** → provides access to that instance.

### Basic Structure

```java
public class Singleton {

    private static Singleton instance;

    private Singleton() {}

    public static Singleton getInstance() {

        if(instance == null){
            instance = new Singleton();
        }

        return instance;
    }
}
```

### How it works

1. The constructor is **private**, so no other class can create an object.
2. The instance is stored in a **static variable**.
3. The `getInstance()` method returns the **same instance every time**.

---

# 2. Why We Need Singleton Pattern

In many applications, creating multiple instances of a class can cause:

* **Resource waste**
* **Inconsistent state**
* **Unexpected behaviour**

Singleton solves this by **centralizing control** of the object.

### Common Reasons to Use Singleton

1. **Shared Resource Management**

Example:

* Database connections
* Thread pools
* Cache managers

2. **Global Configuration**

Applications often need a **single configuration source**.

Example:

```
db.url
db.username
kafka.bootstrap.server
redis.host
```

3. **Centralized Logging**

All services should log through **one logging system**.

4. **Avoid Expensive Object Creation**

Some objects are **heavy to initialize**.

Example:

* Loading configuration files
* Initializing connection pools
* Loading machine learning models

Singleton ensures the object is **created only once**.

---

# 3. Real World Use Cases

Singleton is commonly used in **large scale backend systems and microservices**.

## Configuration Manager

Loads application configuration once and shares it across the system.

Example:

```java
ConfigManager.getInstance().get("db.url");
```

---

## Logger

Logging frameworks maintain a **single logging instance**.

Example libraries:

* Log4j
* Logback
* SLF4J

---

## Cache Manager

A single cache manager controls the entire caching layer.

Example:

```
RedisCacheManager
EhCacheManager
```

---

## Database Connection Pool Manager

Connection pools manage a **limited set of database connections**.

Examples:

* HikariCP
* Apache DBCP

---

## Thread Pool Manager

Applications maintain **shared thread pools**.

Example:

```java
ExecutorService executor = Executors.newFixedThreadPool(10);
```

---

## Spring Beans

In **Spring Framework**, beans are **Singleton by default**.

Example:

```java
@Service
public class OrderService {
}
```

Spring creates **one instance per container**.

---

# 4. Problems with Basic Singleton

The basic singleton implementation has several issues.

### 1. Not Thread Safe

If two threads access the method simultaneously:

```java
if(instance == null)
```

Both threads may create **two different objects**.

---

### 2. Difficult Unit Testing

Singletons create **global state**, which makes tests harder.

Example:

```
Tests may interfere with each other.
```

---

### 3. Hidden Dependencies

When classes directly access a Singleton:

```
ConfigManager.getInstance()
```

Dependencies become **hidden and tightly coupled**.

---

### 4. Violates Single Responsibility Principle

The class becomes responsible for:

* Business logic
* Object creation
* Lifecycle management

---

# 5. Thread Safety Issues

In multithreaded applications, the basic singleton can fail.

### Example Problem

Two threads execute this simultaneously:

```
Thread 1 → instance == null
Thread 2 → instance == null
```

Both threads create objects.

Result:

```
Two singleton objects exist ❌
```

### Example

```java
public class LazySingleton {

    private static LazySingleton instance;

    public static LazySingleton getInstance() {

        if(instance == null){
            instance = new LazySingleton();
        }

        return instance;
    }
}
```

If two threads call `getInstance()` simultaneously, **two instances may be created**.

### Solutions

To solve thread safety issues we use:

* Synchronization
* Double Checked Locking
* Bill Pugh Singleton
* Enum Singleton

---

# 6. Different Singleton Implementations

Several implementations exist depending on **performance and thread safety requirements**.

---

## 1. Eager Initialization

Object created when the class loads.

```java
public class EagerSingleton {

    private static final EagerSingleton instance = new EagerSingleton();

    private EagerSingleton(){}

    public static EagerSingleton getInstance(){
        return instance;
    }
}
```

### Advantages

* Thread safe
* Simple implementation

### Disadvantages

* Object created even if never used

---

## 2. Lazy Initialization

Object created only when needed.

```java
public class LazySingleton {

    private static LazySingleton instance;

    private LazySingleton(){}

    public static LazySingleton getInstance(){

        if(instance == null){
            instance = new LazySingleton();
        }

        return instance;
    }
}
```

### Problem

Not thread safe.

---

## 3. Synchronized Method Singleton

Thread safety achieved using synchronization.

```java
public class SynchronizedSingleton {

    private static SynchronizedSingleton instance;

    private SynchronizedSingleton(){}

    public static synchronized SynchronizedSingleton getInstance(){

        if(instance == null){
            instance = new SynchronizedSingleton();
        }

        return instance;
    }
}
```

### Problem

Synchronization causes **performance overhead**.

---

## 4. Double Checked Locking

Optimizes synchronization.

```java
public class DoubleCheckedSingleton {

    private static volatile DoubleCheckedSingleton instance;

    private DoubleCheckedSingleton(){}

    public static DoubleCheckedSingleton getInstance(){

        if(instance == null){

            synchronized(DoubleCheckedSingleton.class){

                if(instance == null){
                    instance = new DoubleCheckedSingleton();
                }

            }

        }

        return instance;
    }
}
```

### Why `volatile`?

Prevents **instruction reordering**.

---

## 5. Bill Pugh Singleton

Uses **class loader mechanism**.

```java
public class BillPughSingleton {

    private BillPughSingleton(){}

    private static class Helper{
        private static final BillPughSingleton INSTANCE =
                new BillPughSingleton();
    }

    public static BillPughSingleton getInstance(){
        return Helper.INSTANCE;
    }
}
```

### Advantages

* Thread safe
* Lazy initialization
* No synchronization overhead

---

## 6. Enum Singleton

Recommended by **Effective Java (Joshua Bloch)**.

```java
public enum EnumSingleton {

    INSTANCE;

    public void doSomething(){
        System.out.println("Singleton using Enum");
    }
}
```

### Advantages

* Thread safe
* Prevents reflection attacks
* Prevents serialization issues

---

# 7. When NOT to Use Singleton

Singleton is powerful but **should not be overused**.

Avoid Singleton when:

### 1. Object state must vary

If different components require **different object instances**, singleton is not suitable.

---

### 2. You need better testability

Singleton introduces **global state**, which makes testing harder.

---

### 3. Dependency Injection is preferred

Modern frameworks like **Spring Boot** prefer **Dependency Injection** over manual singletons.

---

### 4. High scalability systems

Global singletons can become **bottlenecks**.

---

# 8. Common Interview Questions

## Q1: What is the Singleton Pattern?

Singleton ensures that a class has **only one instance** and provides a **global access point** to that instance.

---

## Q2: Why is Singleton used?

To manage **shared resources** such as:

* configuration
* logging
* caching
* connection pools

---

## Q3: Is Singleton thread safe?

Basic singleton **is not thread safe**.

Thread safe implementations include:

* synchronized singleton
* double checked locking
* bill pugh singleton
* enum singleton

---

## Q4: Which Singleton implementation is best?

Most recommended implementations:

```
Bill Pugh Singleton
Enum Singleton
```

---

## Q5: Can Singleton be broken?

Yes.

Singleton can be broken using:

1. Reflection
2. Serialization
3. Cloning

Enum Singleton prevents these issues.

---

## Q6: Is Singleton used in Spring?

Yes.

Spring beans are **Singleton by default**.

Example:

```java
@Service
public class OrderService {
}
```

Only one instance exists in the Spring container.

---

# Summary

The Singleton Pattern is widely used in **enterprise applications** for managing shared resources. However, it must be implemented carefully to avoid **thread safety issues, tight coupling, and testing difficulties**.

When used correctly, Singleton provides **efficient resource management and consistent application behavior**.
