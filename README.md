# Student Feedback Management System

A simple web-based system to collect and manage student feedback for courses and faculty, built using **Java**, **Spring Boot**, **Hibernate (JPA)**, and **PostgreSQL**.

This project was built to demonstrate backend development skills, RESTful API design, database modeling, and secure role-based access using Spring Security.

---

## Features

### Core Features

- **Role-based Login System** using Spring Security
  - **Student**: Can submit feedback
  - **Faculty**: Can view and respond to feedback
- **Feedback Module**
  - Students can:
    - Select course and faculty from dropdowns
    - Submit feedback (ratings + comment)
  - Faculty can:
    - View submitted feedback
    - Respond to comments
-----------------------------------------------------------------------------
##  Some APIs are public, like get all courses, get faculties by courseId

- **RESTful APIs** built using Spring Boot
- **Database Integration** using Hibernate and PostgreSQL

## Bonus Features

- Faculty dashboard:
  - See average ratings and total feedback count
- Admin role:
  - Export feedback as CSV


## Roles

| Role     | Capabilities                                              |
|----------|-----------------------------------------------------------|
| Student  | Submit feedback                                           |
| Faculty  | View feedback, respond to comments, view dashboard        |
| Admin    | Export feedback as CSV file, Register faculty           
| Public   | Get all courses, Get all faculties by course Id

## Setup & Run Instructions

### Prerequisites

- Java 17+
- PostgreSQL installed and running
- Maven installed

### Clone the Project

```bash
git clone https://github.com/faizanrehman-sde/student-feedback-portal.git
Configure DB configuration(PostgreSQL)
Run in any IDE 

### Learnig and challenges
1. Learned and implemented the logic to download CSV file
2. Gain proficiency in spring security while building the this project
