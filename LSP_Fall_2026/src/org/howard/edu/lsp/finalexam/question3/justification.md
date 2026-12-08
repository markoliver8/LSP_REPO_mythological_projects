Question 3 — Part C: Justification of Proposed Design

The proposed CRC design improves the original ReservationProcessor by dividing its responsibilities among classes with clearer purposes.

Encapsulation

In the original implementation, all reservation-related fields are public. The proposed design places requester details in Requester, facility details in Facility, and the combined reservation information in Reservation. Those classes can keep their fields private and expose controlled methods. This protects internal state and prevents unrelated classes from changing reservation details directly.

Cohesion and Separation of Responsibilities

The original processReservation() method calculates prices, applies discounts, prints output, writes to a file, and sends a notification. In the proposed design, PricingCalculator handles cost calculations, ReservationRepository handles saving records, and NotificationService handles confirmations. ReservationProcessor coordinates these objects rather than implementing every task itself.

Each class therefore has a more focused responsibility. For example, changing how reservation records are stored should primarily affect ReservationRepository, not the pricing logic.

Coupling

The original processor is directly coupled to FileWriter and console output. The proposed design places those implementation details behind focused collaborators. ReservationProcessor communicates with a repository and a notification service through their responsibilities instead of performing file and notification work itself. This makes it easier to replace the storage or notification approach without rewriting the entire reservation workflow.

Maintainability and Extensibility

The original facility-rate and requester-discount conditional statements must be edited whenever new categories or rules are added. The proposed design localizes pricing rules in PricingCalculator. As the application grows, facility pricing and requester discounts could be represented with separate policy classes or interfaces so new rules can be introduced with fewer changes to the reservation workflow.

The Reservation, Requester, and Facility classes also give the application clearer domain objects. The repository and notification responsibilities can evolve independently from the reservation's business information.

Overall Justification

The CRC cards create a design with higher cohesion and less coupling than the original single-class implementation. They address the original public-field problem by encapsulating data, and they address the overloaded processReservation() method by assigning pricing, persistence, and notification to separate collaborators. The result is easier to test, maintain, and extend while preserving the existing reservation workflow and functionality.