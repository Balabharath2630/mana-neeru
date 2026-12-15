# Mana Neeru 💧

### Village Drinking Water Complaint Management System

Mana Neeru is a responsive web application designed to help village residents report water-related problems, receive unique complaint IDs, and track complaint resolution.

The project aims to provide a centralized platform for managing household and public water complaints.

## Problem Statement

Residents may experience problems such as:

- Drinking water supply interruptions.
- Public pipeline leakage.
- Damaged public water taps.
- Household pipe leakage.
- Broken household taps.

Reporting and tracking these issues can be difficult without a centralized system.

Mana Neeru aims to simplify complaint registration, categorization, and tracking.

## Version 1 Features

- Resident registration using mobile number and password.
- Resident login.
- Water-related complaint submission.
- Automatic rule-based complaint categorization.
- Unique complaint ID generation.
- Village, area, street, and house number details.
- Resident complaint history.
- Complaint status tracking.
- Basic administrator complaint management.

## Complaint Categories

1. Water supply interruption
2. Public pipeline leakage
3. Public tap damage
4. Household pipe leakage
5. Household tap damage

## Technology Stack

| Component | Technology |
|---|---|
| Frontend | React + Vite |
| Backend | Java + Spring Boot |
| Database | PostgreSQL |
| Infrastructure | Docker |
| Version Control | Git + GitHub |

## Architecture

Mana Neeru follows a modular monolithic architecture.

- React provides the user interface.
- Spring Boot handles business logic and REST APIs.
- PostgreSQL stores application data.
- Docker supports local infrastructure.

## Project Structure

```text
mana-neeru/
├── docs/
│   ├── SRS.md
│   └── architecture.md
├── backend/
├── frontend/
├── infrastructure/
├── README.md
└── .gitignore
```

## Future Scope

- Local plumber registration and service requests.
- Government field worker assignment.
- Higher-level administrative dashboards.
- Water tank construction approval tracking.
- AI-assisted complaint categorization.
- Notifications and application updates.

These features are outside the initial Version 1 implementation.

## Development Philosophy

This project is being developed incrementally.

Every feature will go through:

1. Requirement analysis.
2. Design.
3. Implementation.
4. Testing.
5. Git commit and GitHub push.

The goal is to build a maintainable application while understanding the engineering concepts behind every implementation.

## Project Status

**Current stage:** Requirements and architecture finalized; repository initialization in progress.

---

*Mana Neeru — Making village water issue reporting and tracking simpler.*
