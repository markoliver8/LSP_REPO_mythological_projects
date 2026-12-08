Question 3 — Part B: Proposed Design Using CRC Cards

The proposed design separates reservation information, pricing, processing, persistence, and notification. The following CRC cards describe the classes and how they collaborate.

CRC Card 1

Class: Reservation

Responsibilities:





Store the details of one reservation, including the requester, facility, and number of hours.



Provide controlled access to reservation information.



Represent the reservation being processed.

Collaborators:





Requester



Facility



ReservationProcessor



ReservationRepository



PricingCalculator

CRC Card 2

Class: Requester

Responsibilities:





Store the requester's name, email address, and requester category.



Provide requester information needed for pricing and confirmation.



Encapsulate requester data rather than exposing public fields.

Collaborators:





Reservation



PricingCalculator



NotificationService

CRC Card 3

Class: Facility

Responsibilities:





Store a facility's name and facility type.



Represent the facility associated with a reservation.



Provide facility information needed to determine the applicable rate.

Collaborators:





Reservation



PricingCalculator

CRC Card 4

Class: PricingCalculator

Responsibilities:





Calculate the reservation's base cost from the facility rate and reserved hours.



Apply the appropriate requester discount.



Return the calculated total without printing confirmations or saving records.

Collaborators:





Reservation



Facility



Requester

CRC Card 5

Class: ReservationProcessor

Responsibilities:





Coordinate the reservation workflow.



Ask the pricing component to calculate the total.



Coordinate saving the reservation and sending its confirmation.



Keep the overall workflow separate from pricing, storage, and notification details.

Collaborators:





Reservation



PricingCalculator



ReservationRepository



NotificationService

CRC Card 6

Class: ReservationRepository

Responsibilities:





Save reservation records.



Encapsulate the storage mechanism, such as writing records to a file.



Provide a focused location for future changes to how reservation data is stored.

Collaborators:





Reservation



ReservationProcessor

CRC Card 7

Class: NotificationService

Responsibilities:





Send a reservation confirmation to the requester.



Use the requester's contact information and reservation details.



Encapsulate the notification mechanism.

Collaborators:





Requester



Reservation



ReservationProcessor

CRC Card 8

Class: ReservationConfirmation (optional presentation object)

Responsibilities:





Format the reservation confirmation information, including requester, facility, hours, and total.



Keep confirmation-message formatting separate from reservation pricing and persistence.

Collaborators:





Reservation



Requester



Facility



ReservationProcessor

