# CodeGen

## Overview

CodeGen is a backend API that enables collaborative project management with integrated AI assistance, file exploration, chat history, and subscription billing.

The platform allows users to create projects, invite members, interact with AI via streaming chat, browse project files, and manage subscription plans.

The API is built using Spring Boot and exposes endpoints documented using OpenAPI and Swagger UI.

---

# Features

* User authentication (Signup/Login)
* Project creation and management
* Project member invitations and role management
* AI-powered chat with streaming responses
* Project file browsing and content retrieval
* Usage tracking for AI tokens
* Subscription billing and payment integration
* Plan management
* Object storage using MinIO
* Stripe webhook support for payment events

---

# Tech Stack

* Backend: Java + Spring Boot
* API Documentation: OpenAPI
* API Testing: Swagger UI
* Object Storage: MinIO
* Payment Integration: Stripe
* Streaming Chat: Server Sent Events (SSE)
* Containerization: Docker Compose

---

# Running the Project

## Prerequisites

Before running the project ensure you have:

* Java 17+
* Maven
* Docker installed
* Docker Compose installed

---

# Step 1: Clone the Repository

```bash
git clone <repository-url>
cd project-companion
```

---

# Step 2: Start Infrastructure Services

Before starting the backend server, you must start the required services using Docker Compose.

Run the following command from the project root directory:

```bash
docker compose -f services.docker-compose.yml up
```

This will start required infrastructure services including:

* MinIO (Object Storage)
* Other supporting services defined in the compose file

---

# Step 3: Configure MinIO Storage

After running Docker Compose, the console will display the MinIO URL.

Example:

```
http://localhost:9001
```

Open this URL in your browser to access the MinIO console.

Steps:

1. Login to the MinIO console.
2. Create a new **bucket** that will be used for project storage.
3. Use this bucket for storing project files and assets.

MinIO acts as the object storage system used by the CodeGen backend for managing project files.

---

# Step 4: Run the Backend Application

After the infrastructure services are running, start the backend server.

```bash
mvn spring-boot:run
```

The application will start at:

```
http://localhost:8080
```

---

# API Documentation

Swagger UI:

```
http://localhost:8080/swagger-ui/index.html
```

OpenAPI JSON:

```
http://localhost:8080/v3/api-docs
```

---

# Authentication

Authentication is handled using JWT tokens.

After login or signup, the API returns:

```json
{
  "token": "jwt_token_here",
  "user": {}
}
```

Include the token in requests:

```
Authorization: Bearer <token>
```

---

# AI Chat

### Stream Chat Response

```
POST /api/chat/stream
```

Streams AI-generated responses using Server-Sent Events.

---

# File Management

### Get File Tree

```
GET /api/projects/{projectId}/files
```

Returns the file structure for a project.

### Get File Content

```
GET /api/projects/{projectId}/files/content?path=<file-path>
```

Retrieve the content of a specific file.

Files are stored in MinIO object storage.

---

# Streaming Chat Architecture

AI responses are streamed using Server-Sent Events (SSE), allowing the client to receive incremental responses from the AI model in real time.

Benefits include:

* real-time AI responses
* reduced latency
* token-by-token streaming

---

# Contribution

Contributions are welcome. Fork the repository, create a feature branch, and submit a pull request.

---

# Author

CodeGen Api
