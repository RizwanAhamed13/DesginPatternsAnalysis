# Software Architecture Blueprint - Part 2: Implementation Guide

## 📋 Overview

This guide provides step-by-step implementation instructions for building your application with the architecture planned in **Part 1**.

---

## Phase 6: Project Setup & Structure

### Step 6.1: Create Project Directory Structure

**Command Sequence:**
```bash
mkdir -p YourProjectName/src/{entity,service,controller,view,factory,util}
cd YourProjectName
```

**Expected Structure:**
```
YourProjectName/
├── src/
│   ├── entity/       # Pure data classes
│   ├── service/      # Business logic
│   ├── controller/   # Request orchestration
│   ├── view/         # UI abstraction
│   ├── factory/      # Object creation patterns
│   └── util/         # System utilities
├── docs/             # Documentation
└── README.md
```

### Step 6.2: Create Package Documentation

For each package, create a `package-info.java` or README:

```java
/**
 * Entity layer - Pure data classes with no business logic.
 * Contains domain entities like User, Product, Order.
 */
package entity;
```

---

## Phase 7: Entity Layer Implementation

### Step 7.1: Create Base Entities

**For each entity from Part 1, follow this template:**

```java
package entity;

/**
 * [EntityName] entity - pure data class.
 * Part of Entity layer - contains only data and accessors.
 * [Mention SOLID principle if applicable]
 */
public class [EntityName] {
    // Properties (use private fields)
    private String id;
    private String name;
    // ... other properties
    
    // Constructor
    public [EntityName](String id, String name, ...) {
        this.id = id;
        this.name = name;
        // ... initialize others
    }
    
    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    
    // Setters (only if mutable)
    public void setName(String name) { this.name = name; }
    
    // toString for debugging
    @Override
    public String toString() {
        return "[EntityName]{id='" + id + "', name='" + name + "'}";
    }
}
```

**Example Application (Railway System):**
```java
package entity;

public class User {
    private String userId;
    private String name;
    private String email;
    private String password;
    private String phone;
    
    public User(String userId, String name, String email, String password, String phone) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.phone = phone;
    }
    
    // Getters and setters...
}
```

### Step 7.2: Create Polymorphic Entities (OCP)

**If entity has variants, create abstract base + concrete implementations:**

```java
// Abstract base
package entity;

public abstract class [BaseEntity] {
    protected String id;
    // Common properties
    
    public [BaseEntity](String id, ...) {
        this.id = id;
    }
    
    // Abstract methods for polymorphism
    public abstract [ReturnType] specificMethod();
    
    // Common getters
    public String getId() { return id; }
}
```

```java
// Concrete implementation
package entity;

public class [ConcreteEntity] extends [BaseEntity] {
    private static final double MULTIPLIER = 1.5;
    
    public [ConcreteEntity](String id, ...) {
        super(id, ...);
    }
    
    @Override
    public [ReturnType] specificMethod() {
        // Specific implementation
        return ...;
    }
}
```

**Example Application (Ticket hierarchy):**
```java
// Ticket.java
package entity;

public abstract class Ticket {
    protected String ticketId;
    protected double basePrice;
    
    public abstract double calculatePrice();
    public abstract String getTicketType();
}

// ACTicket.java
package entity;

public class ACTicket extends Ticket {
    private static final double AC_MULTIPLIER = 2.5;
    
    @Override
    public double calculatePrice() {
        return basePrice * AC_MULTIPLIER;
    }
    
    @Override
    public String getTicketType() {
        return "AC";
    }
}
```

### Step 7.3: Add Cloneable Support (Prototype Pattern)

**If entity needs cloning:**

```java
package entity;

public class [EntityName] implements Cloneable {
    // Properties
    
    @Override
    public [EntityName] clone() {
        try {
            [EntityName] cloned = ([EntityName]) super.clone();
            // Deep copy mutable objects if needed
            cloned.someObject = SomeObject.from(this.someObject);
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Cloning not supported", e);
        }
    }
}
```

---

## Phase 8: Service Layer Implementation

### Step 8.1: Create Builder Services (Builder Pattern)

**For entities with 5+ constructor parameters:**

```java
package service;

import entity.[EntityName];

public class [EntityName]Builder {
    // All possible fields
    private String field1;
    private String field2;
    // ... more fields
    
    // Constructor with required fields only
    public [EntityName]Builder(String field1) {
        this.field1 = field1;
        // Set defaults for optional fields
    }
    
    // Fluent setters for optional parameters
    public [EntityName]Builder field2(String field2) {
        this.field2 = field2;
        return this;
    }
    
    public [EntityName]Builder field3(String field3) {
        this.field3 = field3;
        return this;
    }
    
    // Build method with validation
    public [EntityName] build() {
        // Validation
        if (field1 == null) {
            throw new IllegalStateException("Field1 is required");
        }
        
        // Calculate derived values if needed
        
        // Construct and return entity
        return new [EntityName](field1, field2, field3, ...);
    }
}
```

**Example Application (BookingBuilder):**
```java
package service;

import entity.Booking;
import entity.Train;
import entity.Ticket;
import java.util.List;

public class BookingBuilder {
    private String bookingId;
    private String userId;
    private Train train;
    private List<Ticket> tickets;
    
    public BookingBuilder(String bookingId, String userId) {
        this.bookingId = bookingId;
        this.userId = userId;
    }
    
    public BookingBuilder train(Train train) {
        this.train = train;
        return this;
    }
    
    public BookingBuilder tickets(List<Ticket> tickets) {
        this.tickets = tickets;
        return this;
    }
    
    public Booking build() {
        if (train == null || tickets == null) {
            throw new IllegalStateException("Train and tickets required");
        }
        return new Booking(bookingId, userId, train, tickets, ...);
    }
}
```

### Step 8.2: Create Business Logic Services

**For validation, calculations, or complex operations:**

```java
package service;

public class [DomainName]Service {
    
    public boolean validate[Entity]([Entity]  entity) {
        // Validation logic
        return true;
    }
    
    public [ReturnType] calculate[Something](...) {
        // Calculation logic
        return result;
    }
}
```

---

## Phase 9: Factory Layer Implementation

### Step 9.1: Factory Method Pattern

**For polymorphic object creation:**

```java
package factory;

import entity.*;

public class [Entity]Factory {
    
    public enum [Entity]Type {
        TYPE1, TYPE2, TYPE3
    }
    
    public static [BaseEntity] create[Entity]([Entity]Type type, ...) {
        switch (type) {
            case TYPE1:
                return new [Type1Entity](...);
            case TYPE2:
                return new [Type2Entity](...);
            case TYPE3:
                return new [Type3Entity](...);
            default:
                throw new IllegalArgumentException("Unknown type");
        }
    }
}
```

**Example Application (TicketFactory):**
```java
package factory;

import entity.*;

public class TicketFactory {
    public enum TicketClass { AC, SLEEPER, GENERAL }
    
    public static Ticket createTicket(TicketClass ticketClass, String id, ...) {
        switch (ticketClass) {
            case AC:
                return new ACTicket(id, ...);
            case SLEEPER:
                return new SleeperTicket(id, ...);
            case GENERAL:
                return new GeneralTicket(id, ...);
            default:
                throw new IllegalArgumentException("Unknown ticket class");
        }
    }
}
```

### Step 9.2: Prototype Pattern

**For cloning template objects:**

```java
package factory;

import entity.[Entity];
import java.util.HashMap;
import java.util.Map;

public class [Entity]Prototype {
    private Map<String, [Entity]> prototypes;
    
    public [Entity]Prototype() {
        prototypes = new HashMap<>();
        initializePrototypes();
    }
    
    private void initializePrototypes() {
        // Create template instances
        [Entity] template1 = new [Entity](...);
        prototypes.put("TEMPLATE1", template1);
    }
    
    public [Entity] get[Entity](String key) {
        [Entity] prototype = prototypes.get(key);
        if (prototype == null) {
            throw new IllegalArgumentException("Prototype not found");
        }
        return prototype.clone();
    }
    
    public void addPrototype(String key, [Entity] entity) {
        prototypes.put(key, entity);
    }
}
```

---

## Phase 10: Util Layer Implementation

### Step 10.1: Singleton Configuration

**For system-wide configuration:**

```java
package util;

import java.util.HashMap;
import java.util.Map;

public class SystemConfig {
    
    private Map<String, String> settings;
    // Configuration properties
    private double someValue;
    
    // Private constructor
    private SystemConfig() {
        settings = new HashMap<>();
        initializeDefaults();
    }
    
    // Bill Pugh Singleton (thread-safe, lazy)
    private static class SingletonHelper {
        private static final SystemConfig INSTANCE = new SystemConfig();
    }
    
    public static SystemConfig getInstance() {
        return SingletonHelper.INSTANCE;
    }
    
    private void initializeDefaults() {
        // Set default values
        someValue = 1.0;
        settings.put("app.name", "My Application");
    }
    
    // Getters and setters
    public double getSomeValue() { return someValue; }
    public void setSomeValue(double value) { this.someValue = value; }
    
    // Prevent cloning
    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Singleton cannot be cloned");
    }
}
```

---

## Phase 11: View Layer Implementation

### Step 11.1: Create View Interface (ISP + DIP)

```java
package view;

import java.util.List;

public interface IView {
    // Display methods
    void displayMessage(String message);
    void displayError(String error);
    void displaySuccess(String success);
    
    // Input methods
    String getInput(String prompt);
    int getIntInput(String prompt);
    
    // List display
    void displayList(String title, List<?> items);
}
```

### Step 11.2: Create Console Implementation

```java
package view;

import java.util.List;
import java.util.Scanner;

public class ConsoleView implements IView {
    private Scanner scanner;
    
    public ConsoleView() {
        this.scanner = new Scanner(System.in);
    }
    
    @Override
    public void displayMessage(String message) {
        System.out.println("[INFO] " + message);
    }
    
    @Override
    public void displayError(String error) {
        System.out.println("[ERROR] " + error);
    }
    
    @Override
    public String getInput(String prompt) {
        System.out.print(prompt + ": ");
        return scanner.nextLine().trim();
    }
    
    @Override
    public void displayList(String title, List<?> items) {
        System.out.println("\n--- " + title + " ---");
        for (int i = 0; i < items.size(); i++) {
            System.out.println((i+1) + ". " + items.get(i));
        }
    }
    
    public void close() {
        scanner.close();
    }
}
```

---

## Phase 12: Controller Layer Implementation

### Step 12.1: Create Domain Controllers (SRP)

**One controller per business domain:**

```java
package controller;

import entity.*;
import service.*;
import factory.*;
import util.SystemConfig;
import view.IView;

import java.util.*;

public class [Domain]Controller {
    private IView view;
    private Map<String, [Entity]> storage;
    private SystemConfig config;
    
    // Constructor with dependency injection
    public [Domain]Controller(IView view) {
        this.view = view;
        this.storage = new HashMap<>();
        this.config = SystemConfig.getInstance();
    }
    
    // Business operation methods
    public [Entity] create[Entity](...) {
        // Validation
        if (...) {
            view.displayError("Validation failed");
            return null;
        }
        
        // Use factory or builder
        [Entity] entity = [Entity]Factory.create(...);
        // OR
        [Entity] entity = new [Entity]Builder(...)
            .field1(value1)
            .field2(value2)
            .build();
        
        // Store
        storage.put(entity.getId(), entity);
        
        // Success message
        view.displaySuccess("Created successfully");
        return entity;
    }
    
    public [Entity] get[Entity](String id) {
        return storage.get(id);
    }
    
    public List<[Entity]> getAll[Entity]s() {
        return new ArrayList<>(storage.values());
    }
}
```

**Example Application (UserController):**
```java
package controller;

import entity.User;
import view.IView;
import java.util.*;

public class UserController {
    private IView view;
    private Map<String, User> users;
    private User currentUser;
    
    public UserController(IView view) {
        this.view = view;
        this.users = new HashMap<>();
    }
    
    public User registerUser(String name, String email, String password, String phone) {
        // Validation
        if (users.containsKey(email)) {
            view.displayError("Email already exists");
            return null;
        }
        
        // Create user
        String userId = UUID.randomUUID().toString();
        User user = new User(userId, name, email, password, phone);
        users.put(email, user);
        
        view.displaySuccess("Registration successful");
        return user;
    }
    
    public User login(String email, String password) {
        User user = users.get(email);
        if (user == null || !user.getPassword().equals(password)) {
            view.displayError("Invalid credentials");
            return null;
        }
        currentUser = user;
        view.displaySuccess("Login successful");
        return user;
    }
    
    public User getCurrentUser() {
        return currentUser;
    }
}
```

---

## Phase 13: Main Application Implementation

### Step 13.1: Create Main Class with Dependency Injection

```java
import controller.*;
import view.*;
import util.SystemConfig;

public class Main {
    private IView view;
    private [Domain1]Controller controller1;
    private [Domain2]Controller controller2;
    private SystemConfig config;
    
    public Main() {
        // Create view (dependency)
        this.view = new ConsoleView();
        
        // Inject view into controllers
        this.controller1 = new [Domain1]Controller(view);
        this.controller2 = new [Domain2]Controller(view);
        
        // Get singleton config
        this.config = SystemConfig.getInstance();
    }
    
    public void run() {
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = view.getIntInput("Choose option");
            
            switch (choice) {
                case 1:
                    handleOption1();
                    break;
                case 2:
                    handleOption2();
                    break;
                // ... more options
                case 0:
                    running = false;
                    break;
                default:
                    view.displayError("Invalid option");
            }
        }
    }
    
    private void displayMenu() {
        view.displayMessage("\n=== MAIN MENU ===");
        view.displayMessage("1. Option 1");
        view.displayMessage("2. Option 2");
        view.displayMessage("0. Exit");
    }
    
    private void handleOption1() {
        // Call controller methods
        controller1.someOperation(...);
    }
    
    public static void main(String[] args) {
        Main app = new Main();
        app.run();
    }
}
```

---

## Phase 14: Compilation & Testing

### Step 14.1: Compile Project

```bash
# Create output directory
mkdir -p bin

# Compile all sources
javac -d bin src/entity/*.java src/service/*.java src/util/*.java \
      src/factory/*.java src/view/*.java src/controller/*.java src/Main.java
```

### Step 14.2: Run Application

```bash
java -cp bin Main
```

### Step 14.3: Verify Architecture

**Checklist:**
- [ ] All entity classes are in `entity/` package
- [ ] No business logic in entity classes
- [ ] Service classes are in `service/` package
- [ ] Builders are in `service/` package
- [ ] Controllers are in `controller/` package
- [ ] Each controller has single responsibility
- [ ] View interface exists in `view/` package
- [ ] ConsoleView implements IView
- [ ] Controllers depend on IView, not ConsoleView
- [ ] Factory classes are in `factory/` package
- [ ] SystemConfig is singleton in `util/` package
- [ ] Main class uses dependency injection

---

## 🎓 Implementation Patterns Summary

| Pattern | Location | Purpose |
|---------|----------|---------|
| **Entity** | `entity/` | Pure data classes |
| **Builder** | `service/` | Complex object construction |
| **Factory** | `factory/` | Polymorphic object creation |
| **Prototype** | `factory/` | Object cloning |
| **Singleton** | `util/` | Global configuration |
| **Interface** | `view/` | Dependency inversion |
| **Controller** | `controller/` | Request orchestration |

---

## 🚀 Next Steps

Proceed to **Part 3: Design Patterns Deep Dive** for advanced pattern implementations!
