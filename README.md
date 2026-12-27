# CodeAlpha Java Programming Internship Projects

This submission contains two console-based Java projects, meeting the internship requirement to complete at least two tasks.

## Project 1: Student Grade Tracker
Features:
- Add students and their subject marks.
- Validate marks from 0 to 100.
- Calculate average, highest and lowest marks.
- Assign a grade based on the average.
- Display all student reports and search by roll number.
- Uses classes, arrays, ArrayList and methods.

Run:
```bash
cd StudentGradeTracker
javac StudentGradeTracker.java
java StudentGradeTracker
```

## Project 2: Hotel Reservation System
Features:
- View/search available rooms by category.
- Book a room and simulate payment confirmation.
- View booking details and cancel reservations.
- Automatically update room availability.
- Save bookings in `bookings.txt` so they remain after restarting.
- Uses OOP classes, ArrayList, file handling and input validation.

Run:
```bash
cd HotelReservationSystem
javac HotelReservationSystem.java
java HotelReservationSystem
```

## Requirements
- JDK 8 or later
- VS Code with Java Extension Pack (optional, but useful)

## Important
- The payment step is a local simulation only; it does not process real payments.
- The hotel room inventory is sample data and can be edited in `initializeRooms()`.
- `bookings.txt` is created automatically in the HotelReservationSystem folder when a booking is saved.
