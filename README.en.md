![ApplyTrack — Job and internship application tracker](assets/banner.svg)

[Türkçe](README.md) · [Live demo](https://apply-track-eight.vercel.app)

![Java 21](https://img.shields.io/badge/Java-21-4b5563?style=flat)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5-6DB33F?style=flat&logo=springboot&logoColor=white)
![Next.js](https://img.shields.io/badge/Next.js-16-111827?style=flat&logo=nextdotjs&logoColor=white)
![TypeScript](https://img.shields.io/badge/TypeScript-3178C6?style=flat&logo=typescript&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=flat&logo=postgresql&logoColor=white)

# ApplyTrack

A web application built from a problem I encountered while looking for an internship: tracking applications across different companies. ApplyTrack brings application details, status changes and interviews into one workspace.

This repository contains a project overview, actual interface screenshots and selected code excerpts. The full source code is maintained in a separate private repository.

## Features

- Account registration, sign-in and a user-specific workspace.
- Create, edit and delete job/internship applications; search by company or position and filter results.
- Update application status and view its history.
- Schedule interviews and view upcoming or past interviews.
- View application totals, monthly activity and status breakdowns for a selected date range.

**Demo:** [apply-track-eight.vercel.app](https://apply-track-eight.vercel.app). The free backend may restart on the first request and take a few minutes to become ready. The demo does not offer an uptime guarantee.

## Screenshots

Actual application screenshots supplied by the project owner. Account names, personal application details and notes have been redacted; no simulated interface was generated. The screenshots reflect the version in which they were captured.

### Sign-in
![ApplyTrack sign-in screen](assets/screenshots/01-login.png)

### Dashboard
![Application statistics and status breakdown](assets/screenshots/02-dashboard.png)

### Application details
![Application details, status history and interview scheduling](assets/screenshots/03-application-detail.png)

## Architecture

The backend is a **modular monolith**, organized by feature: authentication, applications, interviews and dashboard. The frontend uses Next.js App Router. Browser requests pass through a Next.js BFF to the Spring Boot API.

```mermaid
flowchart LR
    U[Browser] --> N[Next.js / BFF · Vercel]
    N --> A[Spring Boot API · Render]
    A --> D[(PostgreSQL · Supabase)]
```

| Layer | Tools |
|---|---|
| Backend | Java 21, Spring Boot, Spring Security, Spring Data JPA |
| Frontend | Next.js, React, TypeScript, Tailwind CSS |
| Data | PostgreSQL, Flyway migrations |
| Tests / CI | JUnit, PostgreSQL integration tests, Testcontainers, Playwright, axe-core, GitHub Actions |
| Packaging | Maven and Docker |

### Implementation choices

- Database queries are scoped to the authenticated user; another user's records are not returned.
- Application updates use version checks. Status changes and history entries are written in the same transaction.
- The API validates RS256 JWTs. The BFF keeps access tokens in HttpOnly cookies rather than exposing them to browser JavaScript; write requests require origin and CSRF validation.
- Flyway versions the schema and Hibernate validates it. Database constraints and indexes support relationships and queries.
- GitHub Actions runs backend tests, frontend checks, browser tests and Docker verification. The latest inspected run in the main repository passed. This Showcase repository does not build the application.

## Code excerpts

[code-samples/](code-samples/README.md) contains four short examples: an owner-scoped transactional status update, BFF CSRF validation, a PostgreSQL schema and a past-interview isolation test. These are not complete source files; adaptations are documented alongside them.

## Scope

This is a portfolio/demo project. Full source code, deployment configuration, credentials and database contents are not included. Screenshots have only been changed to redact private details.
