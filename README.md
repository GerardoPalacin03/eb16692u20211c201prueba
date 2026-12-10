# Eventora Ticketing Platform

## Overview

Eventora Ticketing Platform is a RESTful API that supports the ticket sales of **Eventora**, a company that
provides technology solutions to organize events in Latin America. This first version focuses on events with
limited capacity: it registers the **tickets** sold to buyers and the **payments** of those tickets, protecting
the card data of the buyers with a one-way hash.

## Authorship

- **Author:** Palacin Lazo Gerardo Valentin
- **Student code:** u20211c201
- **NRC:** 16692
- **Repository:** https://github.com/GerardoPalacin03/eb16692u20211c201prueba

## Architecture

The application follows **Domain-Driven Design** and a **layered architecture** (`domain`, `application`,
`infrastructure` and `interfaces`) organized in bounded contexts:

| Bounded context | Purpose |
|-----------------|---------|
| `ticketing` | `Ticket` aggregate root, `EventId` value object, ticket commands and queries, initial data seeding and the ACL facade `TicketingContextFacade` |
| `billing`   | `Payment` aggregate root, `TicketId` value object, `HashingService` (BCrypt), the ACL service `ExternalTicketingService` and the payment commands and queries |
| `shared`    | Kernel reused by the other contexts: `Result`, `ApplicationError`, `AbstractDomainAggregateRoot`, `EmailAddress`, auditing, naming strategy, error handling, i18n and OpenAPI configuration |

Applied patterns: CQRS, Aggregate, Value Object, Repository (ports and adapters), Assembler, Resource, Result,
Anti-Corruption Layer (facade), Domain Event publisher and Factory method (`reconstitute`).

## Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| POST | `/api/v1/tickets` | Creates a ticket. Returns `201 Created` with the ticket and its generated `id` |
| POST | `/api/v1/payments` | Creates the payment of a ticket. Returns `201 Created`. Unknown ticket, duplicated payment or amount different from the ticket price return `400 Bad Request` |

Error messages are returned in English or Spanish according to the `Accept-Language` header (`en`, `en-US`, `es`, `es-PE`).

## Running the application

1. Install **JDK 27** and **MySQL 8+**.
2. Optionally set `DATABASE_USER` and `DATABASE_PASSWORD` (defaults: `root` / `password`).
3. Run `Eb16692u20211c201PruebaApplication`. The `eventora` schema and the `tickets` and `payments` tables are created on startup.
4. Three tickets are loaded automatically when the application is ready and the `tickets` table is empty.
5. Open `http://localhost:8080/swagger-ui/index.html` to explore the OpenAPI documentation.
6. Use `http/requests.http` from IntelliJ IDEA to try the requests.
