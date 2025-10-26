# Hotel Management System

## Overview  
This project is a **Hotel Management System** built using Java (backend) and appropriate persistence and UI layers to manage hotel operations including room bookings, guest records, and billing.

## Features  
- Manage rooms (add, edit, view, delete)  
- Guest registration and check-in/check-out workflows  
- Booking management: assign rooms, track stay duration  
- Billing/invoice generation for guests  
- Data persistence for hotel rooms, bookings, guests  
- Console/GUI interface (or web UI) for hotel staff to interact  
- Modular code structure supporting easy extension  

## Technology Stack  
- **Backend**: Java (core Java / Java FX / Swing / Java Servlets)  
- **Database / Persistence**: MySQL / H2 / SQLite (choose whichever your version uses)  
- **Frontend/Interface**: Java FX / Swing (desktop UI) *or* HTML/CSS/JavaScript (web UI) depending on implementation  
- **Build/Tools**: Maven or Gradle  
- **Architecture**: MVC or layered architecture with service, DAO, model layers  

## Getting Started  
### Prerequisites  
- Java JDK 11 or above  
- Maven (or Gradle)  
- Database server (if not using embedded)  

### Setup  
```bash
# Clone the repository
git clone https://github.com/Monica2406/HotelManagementSystem.git
cd HotelManagementSystem

# Build the project
mvn clean install   # or ./gradlew build if using Gradle

# Run the application
java -jar target/HotelManagementSystem-0.0.1-SNAPSHOT.jar   # adjust JAR name as applicable
