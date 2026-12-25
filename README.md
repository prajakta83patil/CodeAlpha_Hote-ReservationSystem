# CodeAlpha_Hote-ReservationSystem
Java based Hotel Reservation System using PostgreSQL

## Project Description
The Hotel Reservation System is a Java-based application developed to manage hotel room bookings. It allows users to view rooms, search for rooms, book rooms, view booking details, and cancel bookings.

## Features
- View All Rooms
- View Available Rooms
- Search Rooms by Room Type
- Book Hotel Rooms
- View Booking Details
- Cancel Bookings
- Calculate Total Booking Amount
- Payment Method Selection (Cash, UPI, Card)
- Store Booking Information in PostgreSQL Database

## Technologies Used
- Java
- JDBC
- PostgreSQL
- Maven
- SQL

## Concepts Used
- Object-Oriented Programming
- Classes and Objects
- Methods
- ArrayList / Collections
- Exception Handling
- Database Connectivity (JDBC)

## Database
Database Name: `HotelReservationDB`

Tables:
- rooms
- customers
- bookings

## How to Run

1. Install Java JDK.
2. Install PostgreSQL.
3. Create the database `HotelReservationDB`.
4. Configure database credentials in `DBConnection.java`.
5. Open the project in VS Code.
6. Run the following commands:

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass=src.main.java.HotelReservationSystem
```

## Developer
Prajakta Patil

## Internship
CodeAlpha Java Programming Internship
