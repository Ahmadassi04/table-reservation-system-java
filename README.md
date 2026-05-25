# Table Reservation Management System

A Java desktop application for managing table reservations.

## Features

- Create new reservations
- Update existing reservations
- Cancel reservations
- Filter reservations by date
- Check table availability by date and time
- Save and load reservation data
- Unit testing with JUnit 5

## Technologies Used

- Java
- Java Swing
- Object-Oriented Programming
- File Handling
- JUnit 5

## Project Structure

```text
table-reservation-system-java/
├── src/
│   ├── Reservation.java
│   ├── ReservationManager.java
│   ├── TableReservationSystem.java
│   └── TableReservationSystemTest.java
├── lib/
│   └── junit-platform-console-standalone-1.7.0.jar
├── README.md
└── .gitignore
```

## How to Run

Compile the project from the project root:

```bash
mkdir out
javac -d out src/Reservation.java src/ReservationManager.java src/TableReservationSystem.java
```

Run the application:

```bash
java -cp out src.TableReservationSystem
```

## How to Run Tests

Compile the project with JUnit:

```bash
mkdir out
javac -cp "lib/junit-platform-console-standalone-1.7.0.jar" -d out src/*.java
```

Run the tests:

```bash
java -jar lib/junit-platform-console-standalone-1.7.0.jar -cp out --scan-classpath
```

## Notes

The application saves reservation data locally in a reservations.dat file. This file is generated automatically when using the application and is not included in the repository.

## Author

Ahmad Assi