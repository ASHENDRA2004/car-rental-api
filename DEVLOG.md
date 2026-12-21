# Development Log

## 2026-12-09 (Week 1)

- Generated the project on start.spring.io (Spring Boot 4.2.0, Java 21, Web MVC, Validation).
- Added springdoc-openapi (Swagger UI) and project docs (README, DEVLOG, AI_USAGE).
- Next: design entities (Customer, Vehicle hierarchy, Branch, Rental) and the package structure.
- Problem: Git was not set up in the project folder at first, so nothing was on GitHub until I initialised it.
- Decision: targeted Java 21 (not 25) so the marker can run it on an older JDK.

## 2026-12-10 (Week 1)

- Built the Vehicle hierarchy (abstract Vehicle → Car, Van, ElectricVehicle), each with its own dailyRate().
- Added Customer, Branch and Rental models with a RentalStatus enum.
- Added a generic CrudStore<T, ID> interface and InMemoryCrudStore base class, plus 4 repositories with sample data.
- Problem: Car did not compile until I added both abstract methods; one commit also missed a file, so I added it in a second commit.
- Decision: one generic store for all repositories, so save/find/delete code is written only once.

## 2026-12-21 (Week 2 summary)

- Added service and controller layers for Customer, Branch and Vehicle with full CRUD (F1, F2), and the one-to-many endpoint GET /customers/{id}/rentals (F5).
- Built the key operation: POST /rentals (rent) and PUT /rentals/{id}/return, with rule 1 (return date after start date, 400) and rule 2 (no overlapping rentals, 409). Added an AppConfig class with a Clock bean, and 8 Mockito tests for RentalService.
- Problem: Vehicle is abstract, so JSON could not be turned into an object. I added a "type" field (CAR, VAN, ELECTRIC) with @JsonTypeInfo. Also, once I pasted code into the wrong file and the build broke, so I fixed it in a new commit (b0dfd4f). Commit 93d1c90 has the wrong message: it actually adds the rent operation.
- Decision: the service gets the date from an injected Clock instead of LocalDate.now(), so tests can use a fixed date and always give the same result.
