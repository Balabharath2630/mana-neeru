
# Mana Neeru — System Architecture

## 1. Architecture Overview

Mana Neeru follows a Modular Monolithic Architecture.

The application consists of three primary layers:

1. Frontend — React + Vite
2. Backend — Java + Spring Boot
3. Database — PostgreSQL

The frontend communicates with the backend through REST APIs using HTTP and JSON.

The backend handles business logic, authentication, validation and database operations.

PostgreSQL stores resident information, complaints and complaint status history.

Docker will be used to manage the local database infrastructure.

## 2. Architecture Design Decision

We selected a Modular Monolithic Architecture for Version 1.

This means all backend modules run inside a single Spring Boot application.

The backend will have separate modules for:

- Authentication
- User Management
- Complaint Management
- Complaint Categorization
- Administration

### Why Modular Monolith?

- Easier to develop and understand.
- Simpler deployment and configuration.
- Fewer infrastructure requirements.
- Clear separation of business responsibilities.
- Can be expanded in the future if required.

Microservices are not necessary for the initial project.

## 3. Frontend Architecture

Technology: React + Vite + JavaScript (JSX)

Responsibilities:

- Display resident registration and login pages.
- Display the complaint submission form.
- Collect complaint details.
- Display suggested complaint categories.
- Display resident complaint history.
- Show complaint status and tracking information.
- Provide administrator pages.

The frontend communicates with Spring Boot through REST APIs.

The frontend must not connect directly to PostgreSQL.

## 4. Backend Architecture

Technology: Java 21 + Spring Boot

Responsibilities:

- Authenticate users.
- Validate incoming requests.
- Manage resident accounts.
- Create and manage complaints.
- Categorize complaints using predefined rules.
- Generate unique complaint tracking numbers.
- Retrieve complaint history.
- Manage complaint status updates.
- Enforce role-based authorization.

### Backend Modules

#### Authentication Module

Handles resident registration, login, password hashing and authentication.

#### User Module

Manages resident profiles and user roles.

#### Complaint Module

Handles complaint creation, retrieval and tracking.

#### Categorization Module

Identifies the appropriate complaint category using predefined rules.

#### Administration Module

Allows authorized administrators to view complaints and update their status.

## 5. Database Architecture

Technology: PostgreSQL

The initial database will contain three main tables:

### users

Stores resident and administrator account information.

Important fields:

- id
- name
- mobile_number
- password_hash
- role
- created_at

### complaints

Stores submitted complaint information.

Important fields:

- id
- complaint_number
- resident_id
- category
- description
- village
- area
- house_number
- landmark
- status
- resolution_note
- created_at
- updated_at

### complaint_status_history

Stores complaint status changes.

Important fields:

- id
- complaint_id
- changed_by
- old_status
- new_status
- changed_at
- note

### Database Relationships

- One resident can submit multiple complaints.
- Each complaint belongs to one resident.
- One complaint can have multiple status history records.
- Each status history record records the administrator who made the change.

## 6. Application Communication Flow

Example: A resident submits a household pipe leakage complaint.

1. Resident opens the React application.
2. Resident fills in the complaint form.
3. React sends an HTTP POST request to Spring Boot.
4. Spring Boot authenticates the resident.
5. Backend validates the complaint information.
6. Categorization logic identifies the complaint category.
7. Backend generates a unique complaint number.
8. Spring Boot saves the complaint in PostgreSQL.
9. PostgreSQL confirms successful storage.
10. Backend returns the complaint details and tracking number.
11. React displays the submission confirmation.

## 7. REST API Design

Base URL:

/api/v1

### Authentication APIs

| Method | Endpoint | Purpose |
|---|---|---|
| POST | /auth/register | Register a resident |
| POST | /auth/login | Authenticate a resident |

### Complaint APIs

| Method | Endpoint | Purpose |
|---|---|---|
| POST | /complaints | Submit a complaint |
| GET | /complaints/my | View resident complaints |
| GET | /complaints/{id} | View complaint details |

### Administration APIs

| Method | Endpoint | Purpose |
|---|---|---|
| GET | /admin/complaints | View all complaints |
| PATCH | /admin/complaints/{id}/status | Update complaint status |

All APIs will use JSON for request and response data.

## 8. Security Architecture

- Passwords will be stored using secure password hashing.
- Authentication will be implemented using Spring Security.
- Role-based authorization will distinguish residents and administrators.
- Residents can access only their own complaint information.
- Only administrators can update complaint statuses.
- Backend validation will be applied to incoming requests.
- Database credentials and other secrets will not be committed to GitHub.

## 9. Project Directory Structure

```text
mana-neeru/
│
├── docs/
│   ├── SRS.md
│   └── architecture.md
│
├── backend/
│   └── Spring Boot application
│
├── frontend/
│   └── React + Vite application
│
├── infrastructure/
│   └── Docker Compose configuration
│
├── README.md
└── .gitignore
```

## 10. Infrastructure

Docker will be used to run PostgreSQL during development.

Docker Compose will define the database service, environment configuration, port mapping and persistent storage.

The Spring Boot application will connect to PostgreSQL using its configured datasource.

The database connection will be independently tested before backend implementation.

## 11. Future Architecture Extensions

Future versions may introduce:

- Local plumber registration and assignment.
- Government field worker management.
- Higher-level government monitoring dashboards.
- Water tank construction approval workflows.
- AI-assisted complaint classification.
- Notification services.

These extensions are not part of Version 1.

## 12. Development and Version Control

Git will track source code and documentation changes.

GitHub will host the public repository.

Each implementation milestone will be:

1. Designed.
2. Implemented.
3. Tested.
4. Committed.
5. Pushed to GitHub.

The project will be developed incrementally with a focus on maintainability, security and understanding the underlying engineering concepts.
### Future Architecture Evolution

Version 1 will use a Modular Monolithic Architecture.

The backend modules will maintain clear boundaries and separation
of responsibilities to support potential future migration to
Microservices.

When business requirements and operational needs justify it,
individual modules may be extracted into independently deployable
Spring Boot services.

Possible future services:

- Authentication Service
- User Service
- Complaint Service
- Plumber Service
- Approval Service
- Notification Service

The migration will be incremental rather than a complete rewrite.

Microservices will introduce independent deployment, service
communication and data ownership where appropriate.

This evolution is planned for future versions and is not part
of Version 1.
