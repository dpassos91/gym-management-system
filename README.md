# 🏋️ Gym Management System

![Java](https://img.shields.io/badge/Java-21-red)
![Maven](https://img.shields.io/badge/Maven-C71A36)
![JUnit](https://img.shields.io/badge/JUnit-5-success)
![Log4j2](https://img.shields.io/badge/Log4j2-Logging-blue)
![JSON](https://img.shields.io/badge/JSON-Persistence-lightgrey)

> A console-based gym management application built with **Java**, focused on applying object-oriented programming principles, user role management and clean software design.

![Main Menu](assets/MainMenu.png)

---

## 📌 Project Overview

This project was developed to simulate the day-to-day management of a gym through a console application.

It supports multiple user roles, class scheduling, subscription management, attendance tracking, payments and statistics while emphasising clean object-oriented design and separation of responsibilities.

---

## ✨ Highlights

- 👥 Multiple user roles (Receptionist, Instructor and Member)
- 🏋️ Class scheduling and management
- 📅 Attendance tracking
- 💳 Subscription and payment management
- 📊 Gym statistics
- 💾 JSON data persistence
- 🧪 Unit testing with JUnit
- 📚 Javadoc documentation

---

## 📸 Screenshots

A quick look at the application's console interface.

![Login](assets/Login.png)

![Main Menu](assets/MainMenu.png)

![Statistics](assets/Statistics.png)

---

## 🛠 Tech Stack

### Core

- Java 21
- Maven
- JUnit 5
- Log4j2

### Persistence

- JSON

---

## 🏗 Object-Oriented Design

```text
                    Utilizador (abstract)
                           │
          ┌────────────────┼────────────────┐
          │                │                │
      Aluno           Professor      Recepcionista
          │                │                │
          └────────────────┼────────────────┘
                           │
                     GestaoGinasio
                           │
      ┌──────────────┬──────────────┬──────────────┐
      │              │              │
    Aula        Pagamento     Subscricao
      │
      ▼
 Estatisticas
```

The project follows an object-oriented design centred around inheritance, encapsulation and clear separation of responsibilities.

Different user roles interact with the system through dedicated menus while the business logic remains organised into specialised domain classes.

---

## 📂 Project Structure

```text
gym-management-system/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── model/
│   │   │   ├── service/
│   │   │   ├── util/
│   │   │   └── Main.java
│   │   │
│   │   └── resources/
│   │
│   └── test/
│       └── java/
│
├── pom.xml
└── README.md
```

---

## 🚀 Installation

### Prerequisites

- Java 21
- Maven

### Clone the repository

```bash
git clone https://github.com/dpassos91/gym-management-system.git
cd gym-management-system
```

### Build

```bash
mvn clean package
```

### Run

```bash
mvn exec:java
```

or execute the generated JAR.

---

## ⭐ Technical Highlights

- Object-oriented design
- Inheritance and polymorphism
- Abstract classes
- Encapsulation
- Collection Framework
- Exception handling
- JSON persistence
- Logging with Log4j2
- Unit testing with JUnit
- Javadoc documentation

---

## 📚 What I Learned

Developing this project strengthened my understanding of object-oriented programming by modelling a real-world domain through classes, inheritance and encapsulation.

It also reinforced the importance of designing maintainable software, organising responsibilities across multiple classes and writing unit tests to validate business logic.

---

## 🔭 Future Improvements

- Graphical user interface
- Database integration
- REST API
- User authentication
- Docker support
- Expanded automated testing

---

Originally developed as part of the **Java Fullstack Development Programme (Acertar o Rumo – University of Coimbra)**.
