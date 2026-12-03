# Assignment Tracker

A Java-based desktop application developed to help students organize and manage their academic assignments through an interactive graphical user interface.

## Features

- **Add Assignments:** Create assignment records with subject, title, description and dates.
- **View Assignments:** Display all assignments in a structured table.
- **Update Assignments:** Edit existing assignment details.
- **Delete Assignments:** Remove assignments with confirmation.
- **Search Assignments:** Search assignments by subject or title.
- **Priority Management:** Categorize assignments as Low, Medium or High priority.
- **Status Tracking:** Track assignments as Pending or Completed.
- **Date Management:** Maintain assigned dates, deadlines and submission dates.

## Technologies Used

- Java 17
- Java Swing (GUI)
- JDBC
- MySQL
- Apache Maven

## Database

The application uses MySQL to store assignment records. The SQL database schema is available in the `database/` directory.

## Key Concepts Implemented

- Object-Oriented Programming
- CRUD Operations
- Database Connectivity
- DAO (Data Access Object) Design Pattern
- Event-Driven Programming

## Setup and Execution

1. Clone the repository.
2. Install JDK 17 or later and MySQL.
3. Execute `database/schema.sql` in MySQL.
4. Configure the database connection using the `DB_USER` and `DB_PASSWORD` environment variables.
5. Build the project using Maven:

   ```bash
   mvn clean install
   ```

6. Run `Main.java` to launch the application.

## Author

Vanya Srivastava
