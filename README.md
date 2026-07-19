# Hotel Room Booking Console App

## Project Overview
A text-based Java backend application that simulates a real-world hotel management system. It allows users to view available rooms, capture guest information, calculate dynamic billing, and persist booking data locally via file handling. 

## Visual Showcase

### Project Architecture
![Project Workspace](images/project-workspace.png)

### Application Workflow
![Console Workflow](images/console-workflow.png)

## Features
* Real-time Availability: Browse currently available single, double, and suite rooms.
* Dynamic Billing: Automatically calculates the total cost based on room type and stay duration.
* Data Persistence: Saves all booking records to a CSV file.
* Cancellation Handling: Frees up room availability immediately upon cancellation.
* Automated Invoicing: Generates a formatted ASCII invoice in the console upon successful booking.

## Tech Stack & Concepts Used
* Language: Java (JDK 8+)
* Core Concepts: Object-Oriented Programming (Encapsulation, Classes, Objects)
* Data Structures: ArrayList for dynamic memory management
* I/O: java.io.PrintWriter and FileWriter for CSV data persistence

## Folder Structure

```text
Hotel-Room-Booking-Console-App/
├── .gitignore
├── README.md
├── data/
│   └── bookings.csv
├── images/
│   ├── console-workflow.png
│   └── project-workspace.png
└── src/
    ├── main/
    │   └── Main.java
    ├── model/
    │   ├── Booking.java
    │   ├── Guest.java
    │   └── Room.java
    ├── service/
    │   └── HotelService.java
    └── util/
        └── FileManager.java

```

*Note: Compiled .class files are ignored via .gitignore and are not tracked in this repository.*

## How to Run

1. Clone the repository:

```bash
git clone [https://github.com/m-karthikeya/Hotel-Room-Booking-Console-App.git](https://github.com/m-karthikeya/Hotel-Room-Booking-Console-App.git)

```

2. Navigate to the source folder:

```bash
cd Hotel-Room-Booking-Console-App/src

```

3. Compile the Java files:

```bash
javac main/Main.java

```

4. Execute the application:

```bash
java main.Main

```

## Author

m-karthikeya

