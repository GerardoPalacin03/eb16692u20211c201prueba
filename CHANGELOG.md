# Changelog

All notable changes to the **Eventora Ticketing Platform** will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html) and [Conventional Commits](https://www.conventionalcommits.org/).

---

## [1.0.0] - 2026-12-09

### Added
- **Shared kernel**: `Result`, `ApplicationError`, `AbstractDomainAggregateRoot`, `EmailAddress`, JPA auditing, snake case and plural naming strategy, global exception handling, i18n (EN/ES) and OpenAPI configuration.
- **Ticketing**: `Ticket` aggregate with the `EventId` value object, `POST /api/v1/tickets`, automatic seeding of three tickets on `ApplicationReadyEvent` and the `TicketingContextFacade` ACL.
- **Billing**: `Payment` aggregate with the `TicketId` value object, `POST /api/v1/payments`, BCrypt `HashingService` and `ExternalTicketingService` ACL.
- **Documentation**: README, OpenAPI annotations, JavaDoc and `http/requests.http` sample requests.
