# Railway Booking System - Refactored Architecture

A comprehensive railway booking system demonstrating **MVC Architecture**, **SOLID Principles**, and **Creational Design Patterns** in Java.

## 🏗️ Refactored Architecture

### Model Layer (Organized Structure)
```
model/
  ├── entity/     # Pure data classes (7 classes)
  └── service/    # Business logic (1 class)
```

**Key Improvement:** Entity and service layers are now **grouped under the `model` package** for better organization and cohesion.

## 📁 Complete Project Structure

```
RailwayBookingSystem/
├── src/
│   ├── model/                          # Model Layer (Data + Business Logic)
│   │   ├── entity/                     # Pure data classes
│   │   │   ├── User.java               # User entity (SRP)
│   │   │   ├── Train.java              # Train entity with Cloneable
│   │   │   ├── Ticket.java             # Abstract ticket (OCP)
│   │   │   ├── ACTicket.java           # AC ticket implementation (LSP)
│   │   │   ├── SleeperTicket.java      # Sleeper ticket implementation (LSP)
│   │   │   ├── GeneralTicket.java      # General ticket implementation (LSP)
│   │   │   └── Booking.java            # Booking entity
│   │   └── service/                    # Business logic
│   │       └── BookingBuilder.java     # Builder Pattern
│   ├── view/                           # View Layer
│   │   ├── IView.java                  # View interface (ISP, DIP)
│   │   └── ConsoleView.java            # Console implementation
│   ├── controller/                     # Controller Layer
│   │   ├── UserController.java         # User operations (SRP)
│   │   ├── TrainController.java        # Train operations (SRP)
│   │   └── BookingController.java      # Booking operations (SRP)
│   ├── factory/                        # Creational Patterns
│   │   ├── TicketFactory.java          # Factory Method Pattern
│   │   └── TrainPrototype.java         # Prototype Pattern
│   ├── util/                           # Utilities
│   │   └── SystemConfig.java           # Singleton Pattern
│   └── Main.java                       # Application Entry Point
├── docs/                               # Comprehensive Documentation
│   ├── Architecture-Guide-Part1-Requirements-Planning.md
│   ├── Architecture-Guide-Part2-Implementation.md
│   ├── Architecture-Guide-Part3-Design-Patterns.md
│   └── Interactive-Architecture-Guide.html
└── README.md                           # This file
```

## 🎯 SOLID Principles Applied

### 1. Single Responsibility Principle (SRP)
- Each class has one reason to change
- `model.entity.User` handles user data only
- `controller.UserController` manages user operations only
- `controller.BookingController` manages booking operations only
- `controller.TrainController` manages train operations only

### 2. Open/Closed Principle (OCP)
- `model.entity.Ticket` is an abstract class, open for extension
- New ticket types can be added without modifying existing code
- `factory.TicketFactory` allows adding new ticket types without changing the factory interface

### 3. Liskov Substitution Principle (LSP)
- All ticket subtypes can be used interchangeably
- Any `Ticket` reference can hold any ticket subtype
- `ConsoleView` can be replaced with any `IView` implementation

### 4. Interface Segregation Principle (ISP)
- `IView` interface contains only essential view methods
- Clients don't depend on methods they don't use

### 5. Dependency Inversion Principle (DIP)
- Controllers depend on `IView` abstraction, not `ConsoleView` concrete class
- `TicketFactory` returns `Ticket` abstraction, not concrete ticket types
- High-level modules don't depend on low-level modules

## 🎨 Creational Design Patterns

### 1. Factory Method Pattern
**File**: `src/factory/TicketFactory.java`

Creates different ticket types based on class selection:
```java
Ticket ticket = TicketFactory.createTicket(
    TicketClass.AC, 
    ticketId, 
    trainNumber, 
    passengerName, 
    seatNumber, 
    basePrice
);
```

### 2. Builder Pattern
**File**: `src/model/service/BookingBuilder.java`

Constructs complex `Booking` objects step by step:
```java
Booking booking = new BookingBuilder(bookingId, userId)
    .train(train)
    .tickets(tickets)
    .contactEmail(email)
    .contactPhone(phone)
    .paymentStatus("CONFIRMED")
    .build();
```

### 3. Singleton Pattern
**File**: `src/util/SystemConfig.java`

Ensures single instance of system configuration:
```java
SystemConfig config = SystemConfig.getInstance();
double pricePerKm = config.getBasePricePerKm();
```

### 4. Prototype Pattern
**File**: `src/factory/TrainPrototype.java`

Clones train objects for different schedules:
```java
TrainPrototype prototype = new TrainPrototype();
Train train = prototype.getTrainSchedule("RAJDHANI", departureTime, arrivalTime);
```

## 🚀 How to Run

### Compile the project:
```bash
cd /Users/rizwanahamed/Desktop/RailwayBookingSystem
javac -d bin src/model/entity/*.java src/model/service/*.java src/util/*.java \
      src/factory/*.java src/view/*.java src/controller/*.java src/Main.java
```

### Run the application:
```bash
java -cp bin Main
```

## 💡 Features

1. **User Registration & Login**
   - Register new users with validation
   - Login with email and password
   - Sample user: `john@example.com` / `password123`

2. **Train Search**
   - View all available trains
   - Search by source and destination
   - Check seat availability

3. **Ticket Booking**
   - Book tickets for multiple passengers
   - Choose ticket class (AC, Sleeper, General)
   - Automatic price calculation based on class
   - Uses Factory Pattern for ticket creation
   - Uses Builder Pattern for booking creation

4. **Booking Management**
   - View all user bookings
   - Cancel existing bookings
   - Automatic seat release on cancellation

5. **System Configuration**
   - View system settings (Singleton)
   - Base price per kilometer
   - Maximum bookings per user
   - Maintenance mode toggle

## 📚 Documentation

Comprehensive guides are available in the `/docs` folder:

1. **Architecture-Guide-Part1-Requirements-Planning.md**
   - Requirements gathering process
   - Entity identification
   - Use case definition
   - SOLID principles planning
   - Design pattern selection

2. **Architecture-Guide-Part2-Implementation.md**
   - Step-by-step implementation for each layer
   - Code templates
   - Package structure setup
   - Compilation guide

3. **Architecture-Guide-Part3-Design-Patterns.md**
   - Complete pattern explanations
   - When/why to use each pattern
   - Implementation templates
   - Real-world examples

4. **Interactive-Architecture-Guide.html**
   - Visual step-by-step workflow
   - Custom input fields
   - Interactive checklist
   - Live structure generator

## 🏆 Architecture Highlights

### Package Organization

| Package | Purpose | Contents |
|---------|---------|----------|
| `model.entity` | Pure data classes | User, Train, Ticket hierarchy, Booking |
| `model.service` | Business logic | BookingBuilder |
| `controller` | Request orchestration | UserController, TrainController, BookingController |
| `view` | UI abstraction | IView, ConsoleView |
| `factory` | Object creation | TicketFactory, TrainPrototype |
| `util` | System utilities | SystemConfig |

### Benefits of Refactored Structure

✅ **Better Organization**: Entity and service logically grouped under model  
✅ **Clear Separation**: Data vs. business logic clearly distinguished  
✅ **Easy Navigation**: Related classes are co-located  
✅ **Scalability**: Easy to add new entities or services  
✅ **Maintainability**: Changes are localized to appropriate packages  

## 📊 Class Relationships

```
Main
 ├── depends on → UserController
 ├── depends on → TrainController
 ├── depends on → BookingController
 └── depends on → IView (interface)
          └── implemented by → ConsoleView

BookingController
 ├── uses → TicketFactory (Factory Pattern)
 ├── uses → BookingBuilder (Builder Pattern)
 ├── uses → TrainPrototype (Prototype Pattern)
 └── uses → SystemConfig (Singleton Pattern)

model.entity.Ticket (abstract)
 ├── extended by → ACTicket
 ├── extended by → SleeperTicket
 └── extended by → GeneralTicket
```

## 🎓 SOLID Compliance Summary

| Principle | Implementation | Location |
|-----------|---------------|----------|
| **SRP** | Separate controllers for different concerns | All controllers |
| **OCP** | Abstract Ticket class extensible without modification | model.entity.Ticket |
| **LSP** | All ticket types substitutable | model.entity.* |
| **ISP** | Lean IView interface | view.IView |
| **DIP** | Controllers depend on IView abstraction | All controllers |

## 🔄 Extensibility

The system is designed for easy extension:
- Add new ticket types by extending `model.entity.Ticket` class
- Replace `ConsoleView` with `GUIView` or `WebView` implementing `IView`
- Add new controllers following SRP
- Extend `TicketFactory` for new ticket types
- Add new train prototypes to `TrainPrototype`
- Add service classes to `model.service` package

---

**Author**: Railway Booking System Development Team  
**Purpose**: Educational demonstration of MVC, SOLID, and Design Patterns  
**Language**: Java 8+  
**Architecture**: MVC with layered model (entity + service)
