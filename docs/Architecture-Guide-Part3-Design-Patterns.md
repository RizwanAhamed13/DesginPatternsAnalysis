# Software Architecture Blueprint - Part 3: Design Patterns Deep Dive

## 📋 Overview

This guide provides comprehensive explanations and implementation patterns for the **4 Creational Design Patterns** used in this architecture, plus guidance on when and how to apply them to YOUR project.

---

## Pattern 1: Factory Method Pattern

### 🎯 When to Use

**Use Factory Method Pattern when:**
- You have a family of related objects with different implementations
- You want to create objects polymorphically without knowing exact class
- Adding new object types should not require modifying existing factory code

**Examples:**
- Different payment methods (Credit Card, Debit Card, UPI, PayPal)
- Different ticket types (AC, Sleeper, General, First Class)
- Different notification channels (Email, SMS, Push, WhatsApp)
- Different report formats (PDF, Excel, CSV, JSON)

### ✅ Benefits

- **Encapsulation**: Object creation logic is centralized
- **Flexibility**: Easy to add new product types
- **Polymorphism**: Returns base type, works with any subtype
- **SOLID**: Supports OCP (Open/Closed Principle) and DIP

### 📐 Structure

```
Factory
  └── createObject(type) : BaseObject
  
BaseObject (abstract/interface)
  ├── ConcreteObjectA
  ├── ConcreteObjectB
  └── ConcreteObjectC
```

### 🔧 Implementation Template

```java
// Step 1: Create abstract base class or interface
package entity;

public abstract class Product {
    protected String id;
    protected double price;
    
    public abstract void doSomething();
    public abstract String getType();
}

// Step 2: Create concrete implementations
package entity;

public class ProductA extends Product {
    @Override
    public void doSomething() {
        System.out.println("ProductA behavior");
    }
    
    @Override
    public String getType() {
        return "TYPE_A";
    }
}

public class ProductB extends Product {
    @Override
    public void doSomething() {
        System.out.println("ProductB behavior");
    }
    
    @Override
    public String getType() {
        return "TYPE_B";
    }
}

// Step 3: Create factory
package factory;

import entity.*;

public class ProductFactory {
    
    public enum ProductType {
        TYPE_A, TYPE_B, TYPE_C
    }
    
    public static Product createProduct(ProductType type, String id, double price) {
        Product product;
        
        switch (type) {
            case TYPE_A:
                product = new ProductA();
                break;
            case TYPE_B:
                product = new ProductB();
                break;
            case TYPE_C:
                product = new ProductC();
                break;
            default:
                throw new IllegalArgumentException("Unknown product type: " + type);
        }
        
        product.id = id;
        product.price = price;
        return product;
    }
    
    // Convenience method with string
    public static Product createProduct(String typeStr, String id, double price) {
        ProductType type = ProductType.valueOf(typeStr.toUpperCase());
        return createProduct(type, id, price);
    }
}

// Step 4: Usage in controller
package controller;

Product product = ProductFactory.createProduct(ProductType.TYPE_A, "P001", 99.99);
product.doSomething();  // Works polymorphically
```

### 💡 Real-World Railway Example

```java
// Entity layer
public abstract class Ticket {
    protected double basePrice;
    public abstract double calculatePrice();
    public abstract String getTicketType();
}

public class ACTicket extends Ticket {
    private static final double AC_MULTIPLIER = 2.5;
    @Override
    public double calculatePrice() {
        return basePrice * AC_MULTIPLIER;
    }
}

// Factory layer
public class TicketFactory {
    public enum TicketClass { AC, SLEEPER, GENERAL }
    
    public static Ticket createTicket(TicketClass ticketClass, ...) {
        switch (ticketClass) {
            case AC: return new ACTicket(...);
            case SLEEPER: return new SleeperTicket(...);
            case GENERAL: return new GeneralTicket(...);
        }
    }
}

// Usage
Ticket ticket = TicketFactory.createTicket(TicketClass.AC, ...);
double price = ticket.calculatePrice();  // Polymorphic call
```

---

## Pattern 2: Builder Pattern

### 🎯 When to Use

**Use Builder Pattern when:**
- Object has many constructor parameters (5+ parameters)
- Some parameters are optional
- Object construction requires validation or complex logic
- You want immutable objects

**Examples:**
- Complex entities: Booking (user, train, tickets, payment, contact)
- Configuration objects: ServerConfig, DatabaseConfig
- Query builders: SQL queries, API requests
- Document builders: PDF, Email, Report

### ✅ Benefits

- **Readability**: Fluent interface is easy to read
- **Flexibility**: Handle optional parameters elegantly
- **Validation**: Validate before object creation
- **Immutability**: Can create immutable objects
- **SOLID**: Separates construction from representation

### 📐 Structure

```
Builder
  ├── required params constructor
  ├── optionalParam1(value) : Builder
  ├── optionalParam2(value) : Builder
  └── build() : Product

Product
  ├── private constructor (takes Builder)
  └── getters only (immutable)
```

### 🔧 Implementation Template

```java
// Step 1: Create entity with private constructor
package entity;

public class ComplexObject {
    // Properties
    private final String requiredField1;
    private final String requiredField2;
    private final String optionalField1;
    private final String optionalField2;
    private final int optionalField3;
    
    // Private constructor - only Builder can call
    private ComplexObject(Builder builder) {
        this.requiredField1 = builder.requiredField1;
        this.requiredField2 = builder.requiredField2;
        this.optionalField1 = builder.optionalField1;
        this.optionalField2 = builder.optionalField2;
        this.optionalField3 = builder.optionalField3;
    }
    
    // Getters only (immutable)
    public String getRequiredField1() { return requiredField1; }
    public String getOptionalField1() { return optionalField1; }
    
    // Inner Builder class (alternative: separate class in service package)
    public static class Builder {
        // Same fields
        private String requiredField1;
        private String requiredField2;
        private String optionalField1;
        private String optionalField2 = "default";  // Default value
        private int optionalField3 = 0;
        
        // Constructor with required params only
        public Builder(String requiredField1, String requiredField2) {
            this.requiredField1 = requiredField1;
            this.requiredField2 = requiredField2;
        }
        
        // Fluent setters for optional params
        public Builder optionalField1(String value) {
            this.optionalField1 = value;
            return this;
        }
        
        public Builder optionalField2(String value) {
            this.optionalField2 = value;
            return this;
        }
        
        public Builder optionalField3(int value) {
            this.optionalField3 = value;
            return this;
        }
        
        // Build with validation
        public ComplexObject build() {
            // Validation
            if (requiredField1 == null || requiredField1.isEmpty()) {
                throw new IllegalStateException("RequiredField1 cannot be null or empty");
            }
            
            // Can compute derived values
            if (optionalField3 == 0) {
                optionalField3 = calculateDefault();
            }
            
            return new ComplexObject(this);
        }
        
        private int calculateDefault() {
            // Some calculation
            return 100;
        }
    }
}

// Step 2: Usage
ComplexObject obj = new ComplexObject.Builder("req1", "req2")
    .optionalField1("opt1")
    .optionalField3(50)
    .build();
```

### 📦 Separate Builder Class (Recommended for refactored architecture)

```java
// Entity (pure data)
package entity;

public class Booking {
    private String bookingId;
    private String userId;
    private Train train;
    private List<Ticket> tickets;
    // ... more fields
    
    // Public constructor (called by Builder)
    public Booking(String bookingId, String userId, Train train, ...) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.train = train;
        // ...
    }
    
    // Getters
}

// Builder (in service layer)
package service;

import entity.Booking;

public class BookingBuilder {
    private String bookingId;
    private String userId;
    private Train train;
    // ... more fields
    
    public BookingBuilder(String bookingId, String userId) {
        this.bookingId = bookingId;
        this.userId = userId;
    }
    
    public BookingBuilder train(Train train) {
        this.train = train;
        return this;
    }
    
    public Booking build() {
        // Validation
        if (train == null) {
            throw new IllegalStateException("Train required");
        }
        
        return new Booking(bookingId, userId, train, ...);
    }
}
```

---

## Pattern 3: Singleton Pattern

### 🎯 When to Use

**Use Singleton Pattern when:**
- Exactly one instance needed system-wide
- Global access point required
- Lazy initialization desired
- Thread safety important

**Examples:**
- Configuration: SystemConfig, AppSettings
- Resource managers: DatabaseConnection, ThreadPool
- Loggers: AppLogger, AuditLogger
- Caches: DataCache, SessionCache

⚠️ **Warning**: Don't overuse! Only use when truly needed.

### ✅ Benefits

- **Controlled access**: Single instance guaranteed
- **Global access**: Available everywhere
- **Lazy initialization**: Created when first needed
- **Thread-safe**: No race conditions
- **Resource optimization**: Reuse expensive objects

### 📐 Bill Pugh Singleton (Recommended)

**Best implementation - thread-safe, lazy, no synchronization overhead:**

```java
package util;

public class SystemConfig {
    
    // Configuration fields
    private double configValue;
    private Map<String, String> settings;
    
    // Private constructor
    private SystemConfig() {
        settings = new HashMap<>();
        initializeDefaults();
    }
    
    // Static inner class - loaded only when getInstance() called
    private static class SingletonHelper {
        private static final SystemConfig INSTANCE = new SystemConfig();
    }
    
    // Global access point
    public static SystemConfig getInstance() {
        return SingletonHelper.INSTANCE;
    }
    
    private void initializeDefaults() {
        configValue = 1.0;
        settings.put("app.name", "My App");
    }
    
    // Configuration methods
    public double getConfigValue() {
        return configValue;
    }
    
    public void setConfigValue(double value) {
        this.configValue = value;
    }
    
    public String getSetting(String key) {
        return settings.get(key);
    }
    
    // Prevent cloning
    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Singleton cannot be cloned");
    }
}

// Usage anywhere
SystemConfig config = SystemConfig.getInstance();
double value = config.getConfigValue();
```

### 🔒 Other Singleton Implementations

**1. Eager Initialization** (thread-safe but not lazy)
```java
public class EagerSingleton {
    private static final EagerSingleton INSTANCE = new EagerSingleton();
    
    private EagerSingleton() {}
    
    public static EagerSingleton getInstance() {
        return INSTANCE;
    }
}
```

**2. Double-Checked Locking** (complex, use Bill Pugh instead)
```java
public class DCLSingleton {
    private static volatile DCLSingleton instance;
    
    private DCLSingleton() {}
    
    public static DCLSingleton getInstance() {
        if (instance == null) {
            synchronized (DCLSingleton.class) {
                if (instance == null) {
                    instance = new DCLSingleton();
                }
            }
        }
        return instance;
    }
}
```

**3. Enum Singleton** (simplest, prevents serialization issues)
```java
public enum EnumSingleton {
    INSTANCE;
    
    private double configValue;
    
    public double getConfigValue() {
        return configValue;
    }
}

// Usage
EnumSingleton.INSTANCE.getConfigValue();
```

---

## Pattern 4: Prototype Pattern

### 🎯 When to Use

**Use Prototype Pattern when:**
- Object creation is expensive (database, network, complex initialization)
- You need many similar objects with slight variations
- Want to avoid subclassing for every configuration
- Need deep copies of complex objects

**Examples:**
- Train schedules: Same train, different times
- Document templates: Same structure, different content
- Game objects: Enemy clones with variations
- Configuration presets: Base config with tweaks

### ✅ Benefits

- **Performance**: Avoid expensive initialization
- **Flexibility**: Runtime customization
- **Simplicity**: No complex subclass hierarchies
- **Reusability**: Template objects for cloning

### 📐 Structure

```
Prototype (Cloneable)
  └── clone() : Prototype

ConcretePrototype extends Prototype
  └── clone() : ConcretePrototype (deep copy)

PrototypeManager
  ├── prototypes Map
  └── getClone(key) : Prototype
```

### 🔧 Implementation Template

```java
// Step 1: Make entity Cloneable
package entity;

public class Prototype implements Cloneable {
    private String name;
    private ComplexObject complexField;  // Needs deep copy
    
    public Prototype(String name, ComplexObject complex) {
        this.name = name;
        this.complexField = complex;
    }
    
    @Override
    public Prototype clone() {
        try {
            Prototype cloned = (Prototype) super.clone();
            
            // Deep copy mutable objects
            cloned.complexField = new ComplexObject(this.complexField);
            
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Cloning not supported", e);
        }
    }
    
    // Setters for customization after cloning
    public void setName(String name) {
        this.name = name;
    }
}

// Step 2: Create prototype manager
package factory;

import entity.Prototype;
import java.util.HashMap;
import java.util.Map;

public class PrototypeManager {
    private Map<String, Prototype> prototypes;
    
    public PrototypeManager() {
        prototypes = new HashMap<>();
        initializePrototypes();
    }
    
    private void initializePrototypes() {
        // Create template instances
        Prototype template1 = new Prototype("Template1", ...);
        prototypes.put("TEMPLATE1", template1);
        
        Prototype template2 = new Prototype("Template2", ...);
        prototypes.put("TEMPLATE2", template2);
    }
    
    public Prototype getPrototype(String key) {
        Prototype prototype = prototypes.get(key);
        if (prototype == null) {
            throw new IllegalArgumentException("Prototype not found: " + key);
        }
        return prototype.clone();
    }
    
    public void addPrototype(String key, Prototype prototype) {
        prototypes.put(key, prototype);
    }
}

// Step 3: Usage
Prototype cloned = manager.getPrototype("TEMPLATE1");
cloned.setName("CustomName");  // Customize after cloning
```

### 💡 Real-World Railway Example

```java
// Entity with cloning support
package entity;

public class Train implements Cloneable {
    private String trainNumber;
    private String trainName;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    
    @Override
    public Train clone() {
        try {
            Train cloned = (Train) super.clone();
            // Deep copy date/time objects
            cloned.departureTime = LocalDateTime.from(this.departureTime);
            cloned.arrivalTime = LocalDateTime.from(this.arrivalTime);
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}

// Prototype manager
package factory;

public class TrainPrototype {
    private Map<String, Train> trainPrototypes;
    
    public TrainPrototype() {
        trainPrototypes = new HashMap<>();
        // Load template trains (expensive operation done once)
        Train rajdhani = new Train("12301", "Rajdhani", ...);
        trainPrototypes.put("RAJDHANI", rajdhani);
    }
    
    public Train getTrainSchedule(String key, LocalDateTime newDeparture, LocalDateTime newArrival) {
        Train template = trainPrototypes.get(key);
        Train cloned = template.clone();
        cloned.setDepartureTime(newDeparture);
        cloned.setArrivalTime(newArrival);
        return cloned;
    }
}

// Usage - creating many schedules efficiently
Train morning = prototype.getTrainSchedule("RAJDHANI", 
    LocalDateTime.of(2026, 1, 22, 6, 0),
    LocalDateTime.of(2026, 1, 22, 18, 0));

Train evening = prototype.getTrainSchedule("RAJDHANI",
    LocalDateTime.of(2026, 1, 22, 18, 0),
    LocalDateTime.of(2026, 1, 23, 6, 0));
```

---

## 🎓 Pattern Selection Guide

Use this decision tree to choose the right pattern:

```
Need to create objects?
│
├── Multiple related types? → Factory Method
│   Example: Different ticket classes
│
├── Complex construction? → Builder
│   Example: Booking with many parameters
│
├── Single instance needed? → Singleton
│   Example: System configuration
│
└── Clone expensive objects? → Prototype
    Example: Train schedules
```

---

## 🏆 Best Practices Summary

1. **Factory Method**
   - Use enums for type safety
   - Return abstract type, not concrete
   - Validate parameters before creation

2. **Builder**
   - Required params in constructor
   - Optional params as fluent setters
   - Validate in build() method
   - Consider immutability

3. **Singleton**
   - Use Bill Pugh pattern (thread-safe, lazy)
   - Prevent cloning
   - Document why singleton is needed

4. **Prototype**
   - Implement deep copy properly
   - Clone mutable objects
   - Provide customization setters
   - Document what gets cloned

---

## ✅ Architecture Completeness Checklist

- [ ] All entities in `entity/` package
- [ ] Builders in `service/` package
- [ ] Factories in `factory/` package
- [ ] Singleton in `util/` package
- [ ] Controllers use dependency injection
- [ ] Views implement interface (DIP)
- [ ] Factory returns abstract types (LSP)
- [ ] Each controller has single responsibility (SRP)
- [ ] Inheritance hierarchies follow LSP
- [ ] No bloated interfaces (ISP)

---

**You now have everything needed to build a production-quality application with SOLID principles and design patterns!** 🎉
