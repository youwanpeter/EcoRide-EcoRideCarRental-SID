# EcoRide Car Rental System (Console, Java 17, Maven)

> Replace the `SID_` prefix with **your Student ID** before submission.

## Run
```bash
mvn -q -e -DskipTests=true package
mvn -q exec:java
```

## Features
- Manage vehicles (seeded rates from brief)
- Make bookings (≥ 3 days in advance, deposit recorded, availability flip)
- Search bookings by name/ID; list bookings by date
- Return vehicle and generate detailed invoice with:
  - Car details
  - Duration & mileage
  - Discounts (≥7 days)
  - Tax by category
  - Deposit handling
  - Final payable amount

## Notes
- Free-km allowance scales with rental days.
- Discount applies to base price before tax.
- No DB: in-memory datastore; simple for coursework demo.
