# 🏞️ Park Ticket Management System (PTMS)

A modern, full-stack web application designed to streamline amusement and theme park ticket generation, visitor categorization, price calculations, and administrative oversight. Built with Java Spring Boot and designed with a clean, responsive UI.

---

## ✨ Features & Functionality

* **🔐 Admin Authentication:** Secure login portal to restrict unauthorized access to administrative functions.
* **🎟️ Dynamic Ticket Generation:** Supports multiple visitor categories (*Indian* and *Foreigner*) with automated fare calculation for adults and children.
* **🖨️ Printable Receipts:** Clean, formatted receipt generation featuring a dedicated print action for visitor records.
* **📊 Real-time Dashboard:** Live metrics tracking total ticket distribution counts categorized by visitor type.
* **📜 Ticket History & Management:** Comprehensive table view logging all generated entries with instant deletion capabilities.
* **📱 Responsive Design:** Styled using Bootstrap 5 with a sleek dark-mode aesthetic compatible across mobile, tablet, and desktop screens.

---

## 🛠️ Technology Stack

* **Backend:** Java 21, Spring Boot 3.3.4, Spring MVC, Spring Data JPA, Hibernate
* **Frontend:** Thymeleaf, HTML5, CSS3, Bootstrap 5, JavaScript
* **Database:** SQLite (Embedded relational database)
* **Build Tool:** Apache Maven
* **Version Control:** Git & GitHub

---

## 📂 Project Architecture

```text
park-ticket-system/
│
├── src/main/java/com/park/
│   ├── controller/      # Web controllers handling routes and HTTP requests
│   ├── model/           # Entity definitions and database mappings (Ticket.java)
│   ├── repository/      # Spring Data JPA interfaces for database operations
│   └── ParkTicketSystemApplication.java # Main Spring Boot entry point
│
├── src/main/resources/
│   ├── templates/       # Thymeleaf HTML views (dashboard, add-ticket, receipt, history, login)
│   └── application.properties # Database configuration and server settings
│
├── pom.xml              # Maven dependencies and configuration
└── README.md            # Project documentation

👨‍💻 Author
S Yuvasri Sampath kumar

MCA Student & Java Developer

GitHub: @syuvasri717sambath
