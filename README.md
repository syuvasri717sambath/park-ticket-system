# 🏞️ Park Ticket Management System (PTMS)

A modern, full-stack web application developed using Java, Spring Boot, Thymeleaf, and SQLite. The Park Ticket Management System simplifies amusement and theme park ticket generation, visitor categorization, automated ticket price calculation, receipt generation, and administrative management through a responsive web interface.

## 🌐 Live Demo

**Live Application:** https://park-ticket-system.onrender.com

**GitHub Repository:** https://github.com/syuvasri717sambath/park-ticket-system

## 📌 Project Overview

The Park Ticket Management System (PTMS) is designed to simplify and automate the ticket booking and management process for amusement and theme parks.

The application allows administrators to generate tickets for different visitor categories, including Indian and foreign visitors, with separate pricing for adults and children.

It provides automated fare calculations, printable ticket receipts, dashboard statistics, and ticket history management. The system follows a Spring Boot MVC architecture, with Thymeleaf for dynamic page rendering and SQLite for database storage.

## ✨ Key Features

- **Admin Authentication:** Secure admin login to restrict unauthorized access to administrative functionalities.
- **Dynamic Ticket Generation:** Generates tickets for Indian and foreign visitors.
- **Visitor Categorization:** Supports adult and child visitor categories with automated ticket pricing.
- **Automated Price Calculation:** Calculates the total ticket amount based on visitor type and category.
- **Printable Ticket Receipts:** Generates formatted ticket receipts with a dedicated print option.
- **Dashboard Analytics:** Displays ticket distribution statistics based on visitor categories.
- **Ticket History:** Maintains a record of previously generated tickets.
- **Ticket Management:** Allows administrators to view and delete ticket records.
- **Responsive Interface:** Provides a user-friendly interface using Bootstrap 5 with a dark-mode design.

## 🛠️ Technology Stack

| Category | Technologies |
|---|---|
| Programming Language | Java 21 |
| Backend Framework | Spring Boot 3.3.4 |
| Backend Architecture | Spring MVC |
| Frontend | HTML5, CSS3, JavaScript |
| UI Framework | Bootstrap 5 |
| Template Engine | Thymeleaf |
| Database | SQLite |
| ORM | Spring Data JPA, Hibernate |
| Build Tool | Apache Maven |
| Containerization | Docker |
| Version Control | Git & GitHub |
| Cloud Deployment | Render |

## 🏗️ Application Architecture

The application follows a layered Spring Boot MVC architecture.

```text
              ADMIN
                |
                v
        FRONTEND INTERFACE
        HTML / CSS / Bootstrap
                |
                v
        THYMELEAF TEMPLATES
                |
                v
       SPRING BOOT CONTROLLERS
                |
                v
          SERVICE LAYER
                |
                v
       SPRING DATA JPA LAYER
                |
                v
             SQLITE
             DATABASE
```

The architecture separates presentation, application logic, and database operations to maintain a structured and manageable application.

## 📂 Project Structure

```text
park-ticket-system/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/park/
│       │       ├── ParkTicketSystemApplication.java
│       │       ├── controller/
│       │       ├── model/
│       │       │   └── Ticket.java
│       │       └── repository/
│       │
│       └── resources/
│           ├── templates/
│           │   ├── dashboard.html
│           │   ├── add-ticket.html
│           │   ├── receipt.html
│           │   ├── history.html
│           │   └── login.html
│           │
│           └── application.properties
│
├── Dockerfile
├── pom.xml
├── .gitignore
└── README.md
```

**Note:** This represents the main application structure. Additional files and packages may exist in the repository.

## ⚙️ Prerequisites

Make sure the following software is installed:

- Java Development Kit (JDK) 21
- Apache Maven (or Maven Wrapper, if included)
- Git
- IntelliJ IDEA, Eclipse, or Visual Studio Code
- Docker (optional, for containerized deployment)

## 🚀 Installation and Setup

### 1. Clone the Repository

```bash
git clone https://github.com/syuvasri717sambath/park-ticket-system.git
```

### 2. Navigate to the Project Folder

```bash
cd park-ticket-system
```

### 3. Build the Application

```bash
mvn clean install
```

### 4. Run the Application

```bash
mvn spring-boot:run
```

### 5. Open in Your Browser

```text
http://localhost:8080
```

The application will be available locally through your browser.

## 🎟️ Ticket Generation and Management

The system provides a simple ticket generation workflow:

1. Administrator logs into the application.
2. Selects the visitor category (Indian or Foreigner).
3. Selects the visitor type (Adult or Child).
4. Enters the required visitor details.
5. The application automatically calculates the ticket price.
6. Generates a printable ticket receipt.
7. Stores the ticket information in the SQLite database.
8. Administrators can view and manage generated tickets through the ticket history section.

## 📊 Dashboard and Analytics

The dashboard provides an overview of ticket generation and visitor distribution.

Key functionalities include:

- Total ticket count.
- Indian visitor ticket statistics.
- Foreigner ticket statistics.
- Visitor category-based ticket tracking.
- Quick access to ticket generation and history management.

## 🖨️ Printable Ticket Receipts

The application generates formatted ticket receipts containing relevant visitor and ticket information.

The print functionality allows administrators to print ticket details for record-keeping and visitor reference.

## 🐳 Docker Deployment

Build the Docker image:

```bash
docker build -t park-ticket-system .
```

Run the Docker container:

```bash
docker run -p 8080:8080 park-ticket-system
```

Make sure the application is configured to use the required deployment port.

## ☁️ Cloud Deployment

The application is deployed using Render.

**Live URL:**

https://park-ticket-system.onrender.com

Deployment workflow:

1. Push the source code to GitHub.
2. Connect the GitHub repository to Render.
3. Configure the Docker build and deployment settings.
4. Configure the required environment variables, if applicable.
5. Deploy the application.
6. Access the application using the generated Render URL.

## 🔒 Security and Reliability

- Admin authentication restricts access to administrative functionalities.
- Spring Data JPA manages database operations.
- Hibernate handles object-relational mapping.
- SQLite provides relational data storage.
- Structured MVC architecture separates application responsibilities.

**Note:** Authentication security depends on the actual implementation and configuration of the application.

## 🔮 Future Enhancements

- Introduce online ticket booking functionality.
- Integrate secure online payment gateways.
- Generate QR-code-based tickets.
- Add visitor booking confirmation notifications.
- Implement advanced ticket sales analytics.
- Add downloadable PDF ticket receipts.
- Introduce role-based access control.
- Improve visitor and booking management features.

## 🎯 Project Objective

The primary objective of the Park Ticket Management System is to develop an efficient and user-friendly ticket management platform using modern Java technologies.

The project demonstrates practical implementation of Spring Boot application development, MVC architecture, database connectivity, dynamic web rendering, ticket generation, automated price calculations, and cloud deployment.

## 👩‍💻 Developer

**S Yuvasri**

MCA Student & Java Developer

GitHub: [@syuvasri717sambath](https://github.com/syuvasri717sambath)

**Technologies:** Java | Spring Boot | Thymeleaf | SQLite | Spring Data JPA | Bootstrap | Docker

⭐ If you find this project useful, consider giving the repository a star on GitHub!

