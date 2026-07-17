# 🤖 Spring AI Assistant

A lightweight AI chatbot backend built with **Spring Boot**, **Spring AI**, **MongoDB**, and **Groq LLaMA 3.1**. It allows users to register, send questions to an AI model, and stores chat history for future reference.

---

## ✨ Highlights

* 🤖 AI-powered chatbot
* 👤 User registration
* 💬 Chat history persistence
* 📦 RESTful APIs
* ⚡ Groq LLaMA 3.1 integration
* 🗄️ MongoDB storage

---

## 🛠️ Technology Stack

* **Java 21**
* **Spring Boot 3.x**
* **Spring AI**
* **MongoDB**
* **Maven**
* **React** (Frontend)
* **Groq LLaMA 3.1**

---

## 🚀 Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/Rajunarasimha18/spring-ai-assistant.git
```

### 2. Configure

Create your own `application.properties` inside:

```
src/main/resources/
```

Add your MongoDB connection and Groq API key.

### 3. Run the application

```bash
mvn spring-boot:run
```

---

## 📡 API Endpoints

### Register User

```
POST /ai-assistant/sign-up
```

### Ask AI

```
POST /ai-assistant/ask
```

Example Request

```json
{
  "email": "user@example.com",
  "question": "Explain Spring AI"
}
```

Example Response

```json
{
  "email": "user@example.com",
  "question": "Explain Spring AI",
  "answer": "Spring AI is...",
  "model": "llama-3.1-8b-instant",
  "responseAt": "2026-07-17T12:30:00"
}
```

---

## 📁 Project Structure

```text
└── com.spring.aiassistant
    ├── chathistory/     # Chat history entity, repository & service
    ├── common/          # Common DTOs, utilities & constants
    ├── exception/       # Global exception handling & custom exceptions
    ├── user/            # User entity, repository & service
    └── AiAssistantApplication.java
```

---

## 🔒 Security

* API keys are excluded from Git using `.gitignore`
* Configuration is managed locally through `application.properties`
* Global exception handling for consistent API responses

---
---

## 👨‍💻 Developer

**Raju Narasimha**

GitHub: https://github.com/Rajunarasimha18
