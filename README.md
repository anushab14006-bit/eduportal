# 📚 EduPortal – AI-Powered Assignment Management System

A role-based assignment platform built with Spring Boot. Teachers create and grade assignments, students submit text or PDF answers, and an integrated **Gemini AI assistant** gives students hints (not direct answers).

> 🔗 **Live demo:** _add your deployed link here_  
> 📸 **Screenshots:** _add 2–3 screenshots here_

## ✨ Features
- **JWT authentication** with BCrypt password hashing and stateless sessions
- **Role-based access control** (Teacher / Student) using Spring Security method security
- **Ownership rules:** teachers can only edit/delete/grade their own assignments and submissions
- **Submissions:** text or PDF (real PDF signature check, server-generated file names, 10 MB limit)
- **Duplicate-submission protection** in code and with a database unique constraint
- **Validation + centralized exception handling** with consistent JSON errors (400/401/403/404/409)
- **Pagination** for assignment listing
- **AI Student Assistant** (Google Gemini) that gives assignment-aware hints

## 🛠️ Tech Stack
Java 17 · Spring Boot · Spring Security (JWT) · Spring Data JPA / Hibernate · MySQL · Docker · HTML/CSS/Vanilla JS · Google Gemini API

## 🔌 API Overview
| Method | Endpoint | Access |
|---|---|---|
| POST | `/auth/register` | Public (teachers need an invite code) |
| POST | `/auth/login` | Public, returns `{ token, role }` |
| GET | `/assignments` | Any logged-in user |
| POST | `/assignments/list` | Any logged-in user (paginated) |
| POST / PUT / DELETE | `/assignments`, `/assignments/{id}` | Teacher (owner only for PUT/DELETE) |
| POST | `/submissions/{assignmentId}` | Student (text answer) |
| POST | `/submissions/submit` | Student (PDF upload) |
| GET | `/submissions/student` | Student (own submissions) |
| GET | `/submissions/assignment/{id}` | Teacher (own assignment) |
| PUT | `/submissions/{id}/evaluate` | Teacher (own assignment) |
| POST | `/api/chat` | Student (AI assistant) |

## 🚀 Run it

### Configuration (environment variables – never commit secrets)
| Variable | Required | Meaning |
|---|---|---|
| `JWT_SECRET` | ✅ | At least 32 random characters |
| `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` | for non-local DB | MySQL connection (defaults to local MySQL) |
| `TEACHER_INVITE_CODE` | to register teachers | If empty, teacher sign-up is disabled |
| `GEMINI_API_KEY` | for the AI assistant | Get one at https://aistudio.google.com/app/apikey |
| `PORT` | optional | Defaults to 8080 |

### Option: Maven
```bash
export JWT_SECRET="at-least-32-random-characters-long-string"
export TEACHER_INVITE_CODE="my-teacher-code"
export GEMINI_API_KEY="your-key"
./mvnw spring-boot:run
```
(Windows PowerShell: `$env:JWT_SECRET="..."`.) MySQL must be running on port 3306.

## ⚠️ Known limitations
- Uploaded PDFs are stored on local disk. On hosts with temporary disks (free tiers) they are lost on restart.
- Teachers cannot yet download student PDFs from the UI.

_Developed by Anusha (anushab14006-bit)_
