# E-Commerce Microservices

This project implements the foundational structure for a decoupled, clean architecture e-commerce application using Spring Boot 3.5.x and Java 21.

---

## 1. Ecommerce Microservices Decomposition

The e-commerce platform is decomposed into three highly cohesive, loosely coupled microservices:
1. **Customer Service**: Manages customer profiles, credentials, and contact/shipping information.
2. **Product Service**: Handles catalog items, descriptions, prices, and stock levels.
3. **Order Service**: Coordinates the ordering lifecycle, calculates total amounts, and transitions order status.

---

## 2. Architecture Diagram

```mermaid
graph TD
    Client[Client Browser / Mobile App]

    subgraph "Customer Service"
        CS[Customer Service API]
        CDB[(customer_db)]
        CS === CDB
    end

    subgraph "Product Service"
        PS[Product Service API]
        PDB[(product_db)]
        PS === PDB
    end

    subgraph "Order Service"
        OS[Order Service API]
        ODB[(order_db)]
        OS === ODB
    end

    Client -->|REST API| CS
    Client -->|REST API| PS
    Client -->|REST API| OS
```

---

## 3. Bounded Context Descriptions

In accordance with Domain-Driven Design (DDD):
* **Customer Service Bounded Context**: Owns the lifecycle of the **Customer** domain entity. It is the single source of truth for user identification, addresses, and profiles.
* **Product Service Bounded Context**: Owns the lifecycle of the **Product** domain entity. It is the single source of truth for inventory items, pricing updates, and stock levels.
* **Order Service Bounded Context**: Owns the lifecycle of the **Order** domain entity. It manages shopping state, calculations, and the order state machine.

---

## 4. Entities and Attributes

| Service | Entity | Attributes |
| :--- | :--- | :--- |
| **customer-service** | `Customer` | `id` (Long, PK)<br>`fullName` (String)<br>`email` (String)<br>`password` (String)<br>`address` (String) |
| **product-service** | `Product` | `id` (Long, PK)<br>`name` (String)<br>`price` (BigDecimal)<br>`stockQuantity` (Integer)<br>`description` (String) |
| **order-service** | `Order` | `id` (Long, PK)<br>`customerId` (Long)<br>`orderDate` (LocalDateTime)<br>`totalAmount` (BigDecimal)<br>`status` (OrderStatus enum: `CREATED`, `PAID`, `SHIPPED`, `CANCELLED`) |

---

## 5. Rationale: Storing `customerId` instead of `Customer` Object

In the `Order` entity, the customer is represented by a simple `Long customerId` field rather than a reference to a `Customer` object. This design decision is crucial for the following reasons:

1. **Avoids Tight Coupling**: Referencing a `Customer` class directly in the `Order` entity would force the `order-service` to import compile-time dependencies or code artifacts from `customer-service`.
2. **Respects DDD Bounded Contexts**: The concept of a "Customer" inside the Customer Service context represents a profile. Inside the Order Service context, the order only needs a logical identifier (`customerId`) to track who placed it. The details of the customer profile are irrelevant to the core business logic of placing an order.
3. **No Shared Database (Database-per-Service)**: Each microservice owns its database. If we mapped a database-level relationship (like a foreign key constraint), it would violate database encapsulation, creating a single point of failure and preventing us from separating schemas.
4. **Independent Deployment**: With logical ID referencing, changes to the `Customer` database schema or structure do not break compilation or storage operations in the `order-service`. The services can be built, updated, and deployed completely independently.
5. **API-based Communication**: Any customer information needed during order placement (such as profile verification or shipping addresses) is fetched dynamically via REST APIs at runtime, rather than sharing code or sharing database tables.

---

## 6. No Cross-Service JPA Relationships

To ensure clean architecture and microservice independence:
* **Absolutely no `@ManyToOne`, `@OneToMany`, or `@OneToOne` relations** are established between entities in different services.
* Database relationships (such as SQL foreign keys) are maintained **only within a service's own database schema** (e.g., between an `Order` and its `OrderItem`s if added, or `Customer` and `Address`). 
* Inter-service relationships are logical references using primary key values (`Long`) and resolved programmatically via API calls.
