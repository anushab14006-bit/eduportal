# 📚 EduPortal - Assignment Management System

EduPortal is a web-based assignment management system designed to streamline the homework process. Teachers can easily create and grade assignments, while students can view their tasks, submit their work, and track their grades.

## ✨ Features
- **Role-Based Access Control:** Dedicated dashboards for Teachers and Students, secured via JWT.
- **Secure Authentication:** User registration and login utilizing Spring Security and JSON Web Tokens.
- **Teacher Workspace:** 
  - Create, view, update, and delete assignments.
  - View all student submissions for specific assignments.
  - Grade submissions and provide individualized feedback.
- **Student Workspace:**
  - View active assignments and track deadlines.
  - Submit answers via text input or by uploading PDF files.
  - Monitor submission statuses, scores, and teacher feedback.
- **Dynamic Modern UI:** A beautiful, responsive, glassmorphism-inspired dark theme built purely with Vanilla HTML, CSS, and JS (no heavy frontend frameworks required).

## 🛠️ Tech Stack
- **Backend:** Java 17, Spring Boot, Spring Security (JWT), Spring Data JPA, Hibernate.
- **Frontend:** HTML5, CSS3 (Custom Glassmorphism Design), Vanilla JavaScript.
- **Database:** MySQL.

## 🚀 How to Run Locally

### Prerequisites
- Installed Java Development Kit (JDK) 17 or higher
- Installed MySQL Server (running locally on default port 3306)

### Setup Instructions
1. **Clone the repository:**
   ```bash
   git clone https://github.com/anushab14006-bit/eduportal.git
   cd eduportal
   ```

2. **Configure the Database:**
   - Open your MySQL client and create a new database:
     ```sql
     CREATE DATABASE eduportal;
     ```
   - Open `src/main/resources/application.properties` and verify your MySQL credentials. Change the password if yours differs from the default:
     ```properties
     spring.datasource.username=root
     spring.datasource.password=password
     ```
   *(Note: The `createDatabaseIfNotExist=true` property is already set, so Spring Boot will attempt to auto-create the database if it doesn't exist yet).*

3. **Run the Application:**
   Start the Spring Boot server using the Maven wrapper:
   ```bash
   ./mvnw spring-boot:run
   ```
   *(Hibernate will automatically generate all necessary database tables on startup).*

4. **Access the Portal:**
   - Open your web browser and navigate to: `http://localhost:8080/login.html`
   - Register a new account (select either the Student or Teacher role) and log in to explore the dashboards.

## 📸 Screenshots
*(To do: Add screenshots of the Login page, Teacher Dashboard, and Student Dashboard here).*

---
*Built with ❤️ using Spring Boot and Vanilla Web Technologies.*
