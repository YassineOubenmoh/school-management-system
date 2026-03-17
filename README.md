📚 School Management System

A Spring Boot application to manage school data including authors, lectures, courses, and sections. This system provides CRUD operations and relationships between entities to simplify academic management.

🏗️ Project Structure

The project is built with Spring Boot and uses JPA/Hibernate for database interactions.

Entities / Tables:

Table	Description
Author	Represents the authors or instructors who can create courses.
Lecture	Represents lectures associated with courses.
Course	Represents the courses offered in the school.
Section	Represents sections or groups of students within a course.
🔗 Relationships

An Author can create multiple Courses (One-to-Many).

A Course can have multiple Lectures (One-to-Many).

A Course can have multiple Sections (One-to-Many).

Each Lecture belongs to a Course.

Each Section belongs to a Course.

⚡ Features

Create, Read, Update, Delete (CRUD) operations for all entities.

Relationship handling between Authors, Courses, Lectures, and Sections.

RESTful API endpoints.

H2 Database for development/testing.

Optional: MySQL/PostgreSQL for production.

🛠️ Technology Stack

Backend: Spring Boot

Database: PostgreSQL

ORM: Spring Data JPA / Hibernate

Build Tool: Maven

Java Version: 21+
