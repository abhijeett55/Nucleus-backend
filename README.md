# Nucleus Backend

<p align="center">
  <b>The backend infrastructure powering Nucleus — a browser-based code editor and online development environment.</b>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-Backend-orange?style=for-the-badge&logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/Spring%20Boot-Backend-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" />
  <img src="https://img.shields.io/badge/Architecture-Microservices-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Execution-Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white" />
  <img src="https://img.shields.io/badge/API-REST-success?style=for-the-badge" />
</p>

---

## 📖 Overview

**Nucleus Backend** provides the server-side infrastructure for Nucleus, a browser-based IDE designed to let developers create projects, manage files, write code, and execute programs through an online workspace.

The backend is organized into multiple service modules, separating authentication, billing, project management, and template management.

It is responsible for handling application APIs, user-related operations, project data, and communication between the frontend and backend systems.

The broader Nucleus platform also uses asynchronous execution workflows, WebSocket communication, and Docker-based isolation for code execution.

## ✨ Core Services

The repository is organized around the following services:

### 1. Authentication Service

Responsible for user authentication and account-related operations.

- User registration and login.
- Authentication and session handling.
- OAuth integration with Google and GitHub.
- JWT-based authentication workflows.
- User identity management.

### 2. Billing Service

Dedicated service for billing-related functionality.

- Billing-related operations.
- Integration with authenticated user workflows.
- Separation of billing responsibilities from other application services.

### 3. Project Service

Responsible for project-related operations within the Nucleus workspace.

- Project management.
- Project-related API operations.
- Managing project information.
- Supporting frontend project workflows.

### 4. Template Service

Responsible for template-related functionality.

- Template management.
- Organizing reusable project templates.
- Supporting template-based project workflows.

## 🏗️ Architecture

Nucleus follows a service-oriented backend architecture, separating application responsibilities into independently organized components.

```text
                 ┌──────────────────────────┐
                 │       Nucleus UI         │
                 │      React + Vite        │
                 └────────────┬─────────────┘
                              │
                     REST API / WebSocket
                              │
                 ┌────────────▼─────────────┐
                 │       API Gateway        │
                 └────────────┬─────────────┘
                              │
          ┌───────────────────┼───────────────────┐
          │                   │                   │
  ┌───────▼────────┐  ┌───────▼────────┐  ┌───────▼────────┐
  │ Authentication │  │    Billing     │  │    Project     │
  │    Service     │  │    Service     │  │    Service     │
  └────────────────┘  └────────────────┘  └────────────────┘
                              │
                     ┌────────▼────────┐
                     │ Template Service│
                     └─────────────────┘

                 ┌──────────────────────────┐
                 │   Code Execution Layer   │
                 │    Docker Isolation      │
                 └──────────────────────────┘
```

*Conceptual architecture illustrating the platform's service responsibilities. Actual routing, communication paths, and deployment topology depend on the implementation.*

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java | Backend development |
| Spring Boot | Backend application framework |
| REST APIs | Frontend-backend communication |
| WebSockets | Real-time communication |
| JWT | Authentication |
| OAuth 2.0 | Third-party authentication |
| Docker | Isolated code execution |
| Git | Version control |

<p align="center">
  <img src="https://skillicons.dev/icons?i=java,spring,docker,postgres,git,maven" alt="Backend Technology Stack" />
</p>

## 📁 Repository Structure

```text
Nucleus-backend/
│
├── authenticationservice/
│   └── ...
│
├── billingservice/
│   └── ...
│
├── projectservice/
│   └── ...
│
├── templateservice/
│   └── ...
│
├── .gitignore
├── GATEWAY.md
└── README.md
```

Each service has its own responsibility within the overall Nucleus backend ecosystem.

## 🔐 Authentication & Security

Authentication is an important part of the Nucleus platform.

The authentication workflow supports:

- User registration and login.
- JWT-based authentication.
- OAuth authentication with Google.
- OAuth authentication with GitHub.
- Protected application workflows.

The backend handles authentication-related operations so that protected resources can be accessed through authenticated application requests.

## ⚡ Code Execution Architecture

One of the central capabilities of Nucleus is its browser-based coding and execution experience.

The platform is designed around an asynchronous execution workflow:

1. A user writes code in the browser-based editor.
2. The frontend submits a code execution request.
3. The backend processes the execution request.
4. Docker provides an isolated execution environment.
5. Execution results are returned to the frontend.
6. WebSocket communication supports real-time execution-status updates.

This approach separates the coding interface from the server-side execution process.

## 🔌 API & Gateway

The repository includes a `GATEWAY.md` document for gateway-related information.

The gateway is intended to provide a central entry point for communication between the frontend and backend services.

Typical gateway responsibilities in this architecture include:

- Routing requests to appropriate services.
- Centralizing API access.
- Supporting authentication-related request handling.
- Simplifying frontend-backend communication.

Refer to `GATEWAY.md` for the repository's gateway-specific configuration and implementation details.

## ⚙️ Getting Started

### Prerequisites

Before running the backend, make sure you have the required development tools:

- Java Development Kit (JDK)
- Maven or Gradle, depending on the service build configuration
- Docker
- Git
- Required environment configuration and database dependencies

Verify your installations:

```bash
java -version
docker --version
git --version
```

### 1. Clone the Repository

```bash
git clone https://github.com/abhijeett55/Nucleus-backend.git
```

### 2. Navigate to the Repository

```bash
cd Nucleus-backend
```

### 3. Explore the Services

```text
authenticationservice/
billingservice/
projectservice/
templateservice/
```

Each service should be configured and started according to its own build configuration and application settings.

### 4. Configure Environment Variables

Configure the required environment variables for each service before starting the backend.

Typical configuration areas include:

- Database connection settings.
- JWT authentication configuration.
- Google OAuth credentials.
- GitHub OAuth credentials.
- Service URLs and ports.
- Docker execution configuration.

**Security:** Never commit passwords, API keys, OAuth client secrets, database credentials, or private keys to the repository.

### 5. Build and Run

Use the build system configured in each service.

For a Maven-based Spring Boot service, the general commands are:

```bash
mvn clean install
mvn spring-boot:run
```

For a Gradle-based service:

```bash
./gradlew build
./gradlew bootRun
```

*These are general Spring Boot commands. Check each service's build files and configuration before running them.*

## 🔄 Development Workflow

The backend development workflow follows a modular approach:

1. Identify the service responsible for the required functionality.
2. Implement