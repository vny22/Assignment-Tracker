# Assignment Tracker

A Java-based desktop application designed to help students organize and manage their academic assignments. The application provides a graphical user interface to manage assignment records and stores data using a MySQL database.

## Features

- **Add Assignments:** Add new assignments and their details.
- **View Assignments:** Display stored assignment records.
- **Update Assignments:** Modify existing assignment information.
- **Delete Assignments:** Remove assignment records.
- **Database Integration:** Store and retrieve assignment data using MySQL.
- **Graphical User Interface:** User-friendly interface developed using Java Swing.

## Technologies Used

- Java
- Java Swing
- JDBC (Java Database Connectivity)
- MySQL
- Maven

## Project Structure

```text
assignment-tracker/
│
├── pom.xml
└── src/
    └── main/
        └── java/
            └── com/assignmenttracker/
                ├── Assignment.java
                ├── AssignmentDAO.java
                ├── AssignmentGUI.java
                ├── DBConnection.java
                └── Main.java
```

## Prerequisites

- Java Development Kit (JDK)
- MySQL Server
- Apache Maven

## Installation and Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/YOUR-USERNAME/assignment-tracker.git
   ```

2. Open the project in an IDE such as IntelliJ IDEA or VS Code.

3. Create the required MySQL database and table.

4. Configure your database URL, username, and password in `DBConnection.java`.

5. Build the project using Maven:

   ```bash
   mvn clean install
   ```

6. Run `Main.java` to launch the application.

## Purpose

This project was developed to apply object-oriented programming concepts, Java
