Question 3 — Part A: Object-Oriented Design Evaluation

The supplied ReservationProcessor has several object-oriented design deficiencies. The main problem is that one class contains data and behavior for several different parts of the reservation workflow instead of assigning those responsibilities to focused objects.

1. Encapsulation

The fields requesterName, requesterEmail, facilityName, facilityType, requesterType, and hours are all declared public. Any other class can directly change these values without going through the ReservationProcessor or a dedicated domain object. This exposes the internal state and makes it difficult to control how reservation information is accessed or updated.

A better design would keep reservation data private inside appropriate objects, such as Reservation, Requester, and Facility, and provide methods that expose only the operations other classes need.

2. Low Cohesion and Too Many Responsibilities

The processReservation() method performs many unrelated jobs. It determines a facility's hourly rate, applies a requester discount, calculates the total, prints a confirmation, writes a record to a file, sends a confirmation message, and prints the processing time.

These responsibilities do not all belong to one class. Calculating a price is different from saving a reservation or notifying a requester. Because the class handles so many concerns, it has low cohesion: its methods and data are not focused on one closely related responsibility.

3. Tight Coupling

ReservationProcessor directly uses FileWriter to save reservation information and directly uses System.out.println to display confirmation details and simulate sending a notification. This ties reservation-processing logic to particular output and storage mechanisms.

If the application later needs to save reservations in a database or send notifications through an email service, the processor itself would need to be modified. Dedicated repository and notification abstractions would reduce this coupling.

4. Limited Extensibility and Conditional Logic

The method contains one conditional chain for facilityType and another for requesterType. Adding a new facility requires changing the facility-pricing conditional. Adding a new requester category or discount requires changing the discount conditional.

This makes the class harder to extend because new business rules require edits to an already large method. Facility-specific pricing and requester-specific discounts would be easier to extend if those rules were represented by separate objects or policies that share common interfaces.

5. Overall Evaluation

The class combines public data, pricing rules, reservation processing, persistence, presentation, and notification. Its responsibilities are not well separated, its internal data is not encapsulated, and it depends directly on specific output and file-writing mechanisms. Dividing the work among focused classes would improve cohesion, reduce coupling, protect object state, and make future changes more localized.