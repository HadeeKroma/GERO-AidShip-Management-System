# GERO AidShip Management System

## Application Description

The GERO AidShip Management System is a JavaFX desktop application designed to assist authorized personnel with managing a fleet of humanitarian aid ships.

The application provides a secure-entry demonstration login interface and a fleet management dashboard where users can view, search, sort, and delete aid ship records.

The system follows the Model-View-Controller (MVC) architectural pattern and uses CSV files for persistent data storage.

## Contributor

- Hadee Kroma (kis702) — Individual Developer

## Features

- User authentication
- Graphical login interface
- Fleet management dashboard
- View all available aid ships
- Search by registration number
- Sort ships alphabetically by name
- Sort ships by registration number
- Delete ships with a confirmation prompt
- Persistent CSV data storage
- Input validation and error handling
- User logout

## Technologies Used

- Java 21
- JavaFX 21.0.2
- FXML
- Apache Maven
- CSV file input/output
- Git and GitHub

## System Requirements

- Java Development Kit (JDK) 21
- A graphical desktop environment
- Internet access for the initial Maven dependency download
- Read and write permissions for the project data directory

The Maven Wrapper is included in this repository, so a separate Maven installation is not required.

## Running the Application

Clone or download the repository and open a terminal in the project root directory containing pom.xml.

### macOS and Linux

Run the following commands:

```
chmod +x mvnw
./mvnw clean javafx:run
```

### Windows

Run the following command:

```
.\mvnw.cmd clean javafx:run
```

The application can also be opened in IntelliJ IDEA as a Maven project.

## Demonstration Login

User credentials are stored in data/users.csv.

The fifth column contains the username, and the sixth column contains the password. Use a fictional demonstration account provided in this file.

## Project Architecture

The application follows the Model-View-Controller design pattern.

### Model

- AidShip
- AidShipManager
- Ship
- User
- Person
- Navigable
- EmergencySupport

The model handles application data, business logic, authentication, and file input/output operations.

### View

- login-screen.fxml
- main-screen.fxml

The FXML files define the graphical user interfaces.

### Controller

- LoginScreenController
- MainScreenController

The controllers handle user interactions and coordinate communication between the model and the view.

### Application Launcher

AidShipApplication initializes the application and manages navigation between the login screen and the main dashboard.

## Data Files

- data/users.csv — Stores demonstration user account information.
- data/aid_ships.csv — Stores humanitarian aid ship records.

Both data files must be present in the project directory for the application to function correctly.

Deleting an aid ship permanently updates aid_ships.csv.

## UML Diagram

## UML Diagram

The following UML class diagram illustrates the
Model-View-Controller architecture, inheritance,
interfaces, and relationships between application
components.

![UML Class Diagram](docs/UML.png)

[PlantUML Source File](docs/UML.puml)

## Known Issues and Limitations

- User passwords are stored as plain text for educational demonstration purposes. This is not suitable for production use.
- Data is stored locally using CSV files rather than a database.
- The application must be launched from the project root directory to locate its data files.
- Adding new ships and editing existing ship information are not currently supported.
- The application requires internet access when Maven dependencies have not already been downloaded.
- The CSV parser does not support quoted fields containing commas.

## Course Information

University of Texas at San Antonio

CS 3443 — Application Programming