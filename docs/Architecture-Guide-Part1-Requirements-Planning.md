# Software Architecture Blueprint - Part 1: Requirements & Planning

## 📋 Overview

This guide walks you through the **complete process** of architecting a software application with **MVC architecture**, **SOLID principles**, and **design patterns** from scratch. Use this for ANY application type.

---

## Phase 1: Requirements Gathering & Domain Understanding

### Step 1.1: Define the Domain
**Questions to Ask:**

1. **What is the core business/problem domain?**
   - Example: Railway booking, E-commerce, Banking, Healthcare, etc.
   - Output: Domain description (1-2 sentences)

2. **Who are the primary users/stakeholders?**
   - Customer, Admin, System Administrator, External Services
   - Output: List of user roles

3. **What are the main business processes?**
   - Example: User registration, Product search, Order placement
   - Output: List of 5-10 core processes

### Step 1.2: Identify Core Entities
**Questions to Ask:**

1. **What are the main "things" in your system?**
   - Look for nouns: User, Product, Order, Payment, Train, Ticket
   - Output: List of potential entities (10-15 candidates)

2. **Which entities are central vs. peripheral?**
   - Central: Core to business logic (User, Order, Product)
   - Peripheral: Supporting data (Address, PhoneNumber)
   - Output: Categorized entity list

3. **What data does each entity hold?**
   - For each entity, list properties
   - Example: User → userId, name, email, password, phone
   - Output: Entity property mapping

**Deliverable:** Entity list with properties

```
Example Output:
- User: userId, name, email, password, phone
- Train: trainNumber, name, source, destination, departureTime, arrivalTime, seats
- Ticket: ticketId, trainNumber, passengerName, seatNumber, price, class
- Booking: bookingId, userId, trainId, tickets[], bookingTime, paymentStatus
```

### Step 1.3: Identify Relationships
**Questions to Ask:**

1. **How do entities relate to each other?**
   - One-to-One, One-to-Many, Many-to-Many
   - Example: One User has Many Bookings

2. **What are the cardinalities?**
   - Must a User have at least one Booking? (No - 0..*)
   - Must a Booking have exactly one User? (Yes - 1)
   - Output: Relationship table

**Deliverable:** Entity Relationship Diagram (ERD)

```
User (1) ──────< (0..*) Booking
Booking (1) ──────< (1..*) Ticket
Train (1) ──────< (0..*) Ticket
```

### Step 1.4: Identify Use Cases
**Questions to Ask:**

1. **What actions can each user role perform?**
   - Customer: Register, Login, Search Trains, Book Ticket, Cancel Booking
   - Admin: Add Train, Update Schedule, View Reports
   - Output: Use case list per role

2. **What is the typical workflow?**
   - Map out step-by-step user journeys
   - Example: Register → Login → Search → Book → Pay → Confirm
   - Output: Use case flowcharts

**Deliverable:** Use Cases Document

```
Use Case 1: Book Train Ticket
Actor: Customer
Precondition: User is logged in
Main Flow:
  1. User searches for trains (source, destination, date)
  2. System displays available trains
  3. User selects a train
  4. User enters passenger details and ticket class
  5. System calculates price
  6. User confirms and pays
  7. System generates booking ID
  8. System sends confirmation
Postcondition: Booking is created, seats are reserved
```

---

## Phase 2: Architecture Planning

### Step 2.1: Choose Architectural Pattern
**Question:** What is your system's complexity and scale?

| System Type | Recommended Pattern |
|-------------|---------------------|
| Simple CRUD app | MVC (Model-View-Controller) |
| Microservices | Layered + Service-Oriented |
| Event-driven system | Event Sourcing + CQRS |
| Real-time app | MVC + Observer Pattern |

**For most applications: Choose MVC**

### Step 2.2: Define Layer Responsibilities

#### **Model Layer → Split into Entity + Service**

**Entity Layer (Pure Data)**
- Contains ONLY data classes
- No business logic
- Getters, setters, constructors
- Example: `User`, `Train`, `Booking`

**Service Layer (Business Logic)**
- Contains business rules
- Object construction logic (Builders)
- Validation
- Example: `BookingBuilder`, `PriceCalculator`

#### **View Layer (UI)**
- User interface abstraction
- Display logic only
- NO business logic
- Example: `IView` (interface), `ConsoleView`, `WebView`

#### **Controller Layer (Orchestration)**
- Coordinates between View and Model
- Request handling
- One controller per business domain
- Example: `UserController`, `BookingController`, `TrainController`

#### **Factory Layer (Object Creation)**
- Encapsulates object creation
- Design pattern implementations
- Example: `TicketFactory`, `TrainPrototype`

#### **Util Layer (Utilities)**
- System-wide utilities
- Configuration, logging, helpers
- Example: `SystemConfig`, `Logger`, `DateUtils`

### Step 2.3: Map Entities to Layers

**Exercise:** For each entity identified in Step 1.2, decide its layer:

| Entity | Layer | Reason |
|--------|-------|--------|
| User | Entity | Pure data class |
| Train | Entity | Pure data class |
| Ticket (abstract) | Entity | Data structure + polymorphism |
| ACTicket, SleeperTicket | Entity | Concrete data types |
| Booking | Entity | Pure data class |
| BookingBuilder | Service | Construction logic |
| SystemConfig | Util | System-wide singleton |

**Deliverable:** Layer assignment table

### Step 2.4: Define Package Structure

**Standard Convention:**
```
src/
├── entity/           # Pure data classes
├── service/          # Business logic
├── controller/       # Request orchestration
├── view/             # UI abstraction
├── factory/          # Object creation patterns
├── util/             # System utilities
└── Main.java         # Entry point
```

**Naming Rules:**
- **Entity classes**: Nouns (User, Train, Booking)
- **Service classes**: Verb + "Builder"/"Service" (BookingBuilder, PaymentService)
- **Controller classes**: Entity + "Controller" (UserController)
- **Factory classes**: Entity + "Factory" or Pattern name (TicketFactory, TrainPrototype)
- **View classes**: "I" prefix for interfaces, implementation name (IView, ConsoleView)

---

## Phase 3: Applying SOLID Principles

### Step 3.1: Single Responsibility Principle (SRP)

**Rule:** Each class should have ONE reason to change.

**Exercise:** For each class, ask "What is its single responsibility?"

✅ **Good:**
- `User` → Hold user data
- `UserController` → Handle user operations (register, login, profile)
- `BookingController` → Handle booking operations (create, cancel, view)

❌ **Bad:**
- `UserManager` → Handles user data + user operations + email sending + validation
  - **Fix:** Split into `User` (entity), `UserController` (operations), `EmailService` (service), `UserValidator` (service)

**Deliverable:** Responsibility matrix

### Step 3.2: Open/Closed Principle (OCP)

**Rule:** Classes should be open for extension, closed for modification.

**Strategy:** Use abstract classes and interfaces for extensibility.

**Exercise:** Identify entities that have multiple types/variants:
- Ticket → ACTicket, SleeperTicket, GeneralTicket
- Payment → CreditCardPayment, DebitCardPayment, UPIPayment

**Implementation:**
1. Create abstract base class: `Ticket`
2. Define abstract methods: `calculatePrice()`, `getTicketType()`
3. Create concrete subclasses: `ACTicket extends Ticket`
4. New ticket types can be added WITHOUT modifying existing code

**Deliverable:** Hierarchy diagrams for extensible entities

### Step 3.3: Liskov Substitution Principle (LSP)

**Rule:** Subclasses must be substitutable for their base class.

**Exercise:** Verify inherited behavior:

✅ **Good:**
```java
Ticket ticket = new ACTicket(...);     // Can substitute
Ticket ticket = new SleeperTicket(...); // Can substitute
double price = ticket.calculatePrice(); // Works for all
```

❌ **Bad:**
```java
class Bird { void fly(); }
class Penguin extends Bird { 
    void fly() { throw new Exception("Can't fly!"); } 
}
// Penguin violates LSP - not substitutable
```

**Deliverable:** Substitution test cases

### Step 3.4: Interface Segregation Principle (ISP)

**Rule:** Clients should not depend on interfaces they don't use.

**Exercise:** Design lean interfaces:

✅ **Good:**
```java
interface IView {
    void displayMessage(String msg);
    String getInput(String prompt);
    void displayError(String error);
}
```

❌ **Bad:**
```java
interface IView {
    void displayMessage(String msg);
    void connectToDatabase();  // ← Not view responsibility
    void sendEmail();          // ← Not view responsibility
}
```

**Strategy:** Keep interfaces focused on a single concern.

**Deliverable:** Interface definitions (5-10 methods max each)

### Step 3.5: Dependency Inversion Principle (DIP)

**Rule:** Depend on abstractions, not concretions.

**Exercise:** Convert concrete dependencies to abstract:

❌ **Bad:**
```java
class BookingController {
    private ConsoleView view;  // ← Concrete dependency
}
```

✅ **Good:**
```java
class BookingController {
    private IView view;  // ← Abstract dependency
    
    public BookingController(IView view) {  // Dependency injection
        this.view = view;
    }
}
```

**Deliverable:** Dependency injection map

---

## Phase 4: Design Pattern Selection

### Step 4.1: Identify Creational Needs

**When to use Creational Patterns:**

| Need | Pattern | Example |
|------|---------|---------|
| Multiple object types from a family | **Factory Method** | Different ticket types (AC, Sleeper, General) |
| Complex object with many parameters | **Builder** | Booking with train, tickets, payment, contact |
| Single global instance | **Singleton** | System configuration, database connection |
| Efficient object copying | **Prototype** | Train schedules (clone template trains) |

**Exercise:** Map your entities to creational patterns:
- List entities with variants → Factory candidates
- List entities with 5+ constructor parameters → Builder candidates
- List system-wide utilities → Singleton candidates
- List objects frequently copied → Prototype candidates

**Deliverable:** Pattern application matrix

### Step 4.2: Pattern Implementation Strategy

For each selected pattern, document:
1. **Which entities/classes** will use it
2. **Why** this pattern is appropriate
3. **How** it will be implemented
4. **Where** it will reside (which package)

**Example:**
```
Pattern: Factory Method
Entities: Ticket (ACTicket, SleeperTicket, GeneralTicket)
Why: Multiple ticket types need to be created polymorphically
How: TicketFactory.createTicket(TicketClass enum) returns Ticket
Where: factory/ package
```

---

## Phase 5: Documentation & Planning Outputs

### Deliverables Checklist:

- [ ] Domain description (1-2 paragraphs)
- [ ] Entity list with properties
- [ ] Entity Relationship Diagram (ERD)
- [ ] Use cases document (5-10 use cases)
- [ ] Layer assignment table
- [ ] Package structure diagram
- [ ] Responsibility matrix (SRP)
- [ ] Hierarchy diagrams (OCP)
- [ ] Interface definitions (ISP)
- [ ] Dependency injection map (DIP)
- [ ] Design pattern application matrix

---

## 🚀 Next Steps

Once Phase 1 (Requirements & Planning) is complete:
1. Review all deliverables with stakeholders
2. Get sign-off on architecture decisions
3. Proceed to **Part 2: Architecture Design & Implementation**

---

## 📝 Template: Quick Start Checklist

Use this for YOUR project:

```
PROJECT NAME: [Your Application Name]
DOMAIN: [E.g., E-commerce, Banking, Healthcare]

1. Core Entities (5-10):
   - 
   - 
   - 

2. User Roles (2-5):
   - 
   - 

3. Main Use Cases (5-10):
   - 
   - 

4. Required Design Patterns:
   - Factory: [ ] Yes [ ] No
   - Builder: [ ] Yes [ ] No
   - Singleton: [ ] Yes [ ] No
   - Prototype: [ ] Yes [ ] No

5. SOLID Principles Check:
   - SRP: [ ] Applied [ ] Not needed
   - OCP: [ ] Applied [ ] Not needed
   - LSP: [ ] Applied [ ] Not needed
   - ISP: [ ] Applied [ ] Not needed
   - DIP: [ ] Applied [ ] Not needed
```

---

**Continue to Part 2** for implementation guidance! 🎯
