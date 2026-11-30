ParkSmart – Smart Parking Management System

ParkSmart is a parking management backend built using Java and Spring Boot. The idea behind this project is to make parking management easier by providing a way to manage parking lots, parking slots, vehicles, and reservations through REST APIs.

I built this project to get hands-on experience with Spring Boot, database management, REST API development, and real-world backend concepts.

Features

- Create and manage parking lots.
- Add parking slots to different parking lots.
- Check available parking slots.
- Register and manage vehicle information.
- Book parking slots for a specific time period.
- Cancel and complete parking reservations.
- Prevent overlapping bookings for the same slot.
- Handle simultaneous booking requests using database locking.

Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- REST APIs

Project Structure

The project follows a layered architecture to keep the code organized and easy to maintain.

src/main/java/com/parksmart/
│
├── controller/   # REST API endpoints
├── entity/       # Database entities
├── repository/   # Database operations
├── service/      # Business logic
└── ParksmartApplication.java

Getting Started

Prerequisites

Before running the project, make sure you have:

- Java
- Maven
- MySQL

1. Clone the repository

git clone YOUR_GITHUB_REPOSITORY_URL
cd ParkSmart

2. Create the database

Open MySQL and run:

CREATE DATABASE parksmart;

3. Configure database connection

Set your database credentials as environment variables:

export DB_USERNAME=parksmart_user
export DB_PASSWORD=your_mysql_password

Make sure your "application.properties" uses these variables.

4. Run the application

mvn spring-boot:run

The application will start at:

"http://localhost:8080"

API Endpoints

Module| Base URL
Parking Lots| "/api/parking-lots"
Parking Slots| "/api/parking-slots"
Vehicles| "/api/vehicles"
Bookings| "/api/bookings"

What I Learned

While working on ParkSmart, I focused on understanding how a real backend application is structured and how its different components work together.

Some of the concepts I explored include:

- Building REST APIs using Spring Boot.
- Connecting Java applications with MySQL.
- Managing database relationships using JPA and Hibernate.
- Separating business logic from controllers.
- Handling booking conflicts and overlapping reservations.
- Using transactions and database locking.

Future Improvements

I plan to improve the project further by adding:

- User authentication and role-based access.
- Swagger API documentation.
- Automated testing.
- Payment integration.
- A frontend for managing parking reservations.

---

Built by Kaustav Nag

This project is part of my journey of learning Java backend development and building practical applications with Spring Boot.
