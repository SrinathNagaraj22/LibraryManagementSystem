# Library Management System (LLD)

This project is a Low-Level Design (LLD) implementation of a Library Management System built using Java. It supports book management, patron management, lending operations, and reservation handling.

The system is designed using Object-Oriented Programming principles, follows SOLID principles, and incorporates design patterns like Strategy and Factory.


# Features

* Add, remove, and search books
* Manage multiple copies of books
* Register and update patrons
* Checkout and return books
* Track patron borrowing history
* Reservation system using queue (FIFO)

# Design Approach

The system is structured using a service-based architecture:

BookService → Manages books and book copies 
PatronService → Handles patron registration and update.
LendingService → Manages book checkout and return
ReservationService → Handles reservation queues


# Design Patterns Used
1. Strategy Pattern
Used to calculate due dates dynamically
Example: Normal vs Premium users have different borrowing durations

2. Factory Pattern 
Used to create `BorrowRecord` objects
Centralizes object creation and improves maintainability


