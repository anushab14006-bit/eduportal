# 📚 EduPortal - AI-Powered Assignment Management System

EduPortal is a modern, web-based assignment management system designed to streamline the homework process. It features a beautiful glassmorphism UI and an integrated **AI Student Assistant** to guide students through their learning journey.

## ✨ Features
- **🤖 AI Student Assistant**: A built-in chatbot powered by Google Gemini that provides context-aware guidance for specific assignments.
- **🔐 Role-Based Access Control**: Dedicated dashboards for Teachers and Students, secured via JWT.
- **📝 Teacher Workspace**: Create, view, update, and grade assignments with student submission tracking.
- **🎓 Student Workspace**: View active assignments, track deadlines, and submit work (text or PDF).
- **🎨 Modern UI**: A stunning, responsive, dark-themed glassmorphism interface built with Vanilla HTML, CSS, and JS.
- **🗄️ Persistence**: Fully integrated with MySQL for robust data storage.

## 🛠️ Tech Stack
- **Backend**: Java 17, Spring Boot, Spring Security (JWT), Spring Data JPA, Hibernate.
- **Frontend**: HTML5, CSS3, Vanilla JavaScript.
- **AI Integration**: Google Gemini AI (Generative Language API).
- **Database**: MySQL.

## 🚀 Setup Instructions

### Prerequisites
- JDK 17+
- MySQL Server (port 3306)
- Google Gemini API Key ([Get one here](https://aistudio.google.com/app/apikey))

### Installation
1. **Clone the Repo**:
   ```bash
   git clone https://github.com/anushab14006-bit/eduportal.git
   cd eduportal
   ```

2. **Database Setup**:
   - Create a database named `eduportal` in MySQL.
   - Configure your credentials in `src/main/resources/application.properties`.

3. **AI Configuration**:
   - In `application.properties`, set your API key:
     ```properties
     gemini.api.key=YOUR_API_KEY_HERE
     ```

4. **Run**:
   ```bash
   ./mvnw spring-boot:run
   ```

## 🤖 AI Assistant Usage
Students can access the assistant via the floating **💬 Ask AI** button. 
- **Context Aware**: Select a specific assignment from the chat dropdown to give the AI context about what you're working on.
- **Helpful Guidance**: The AI is programmed to act as a teaching assistant—offering hints and explanations rather than just giving away direct answers.

---
*Developed by Anusha (anushab14006-bit)*
