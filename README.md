# Personal Microservices

A robust, scalable microservices architecture built with Java, Spring Boot, Spring Cloud, and Docker.

## Overview

This project demonstrates a complete microservices ecosystem handling user management, todo lists, reminders, and email notifications. It employs modern cloud-native patterns including service discovery, centralized configuration, and API gateway routing.

## Architecture

The system consists of the following core components:

*   **API Gateway**: Entry point for all client requests, routing to appropriate services.
*   **Discovery Server (Eureka)**: Service registry for dynamic discovery.
*   **Config Server**: Centralized configuration management for all services.
*   **OAuth Server**: Authentication and authorization server issuing JWT tokens.
*   **Admin Server**: Monitoring and management dashboard.

### Functional Services

*   **User Service**: Manages user accounts and authentication data.
*   **Todo Service**: Core domain service for managing todo items.
*   **Reminder Service**: Handles scheduling and reminders.
*   **Mail Service**: Asynchronous email delivery system.

## Getting Started

### Prerequisites

*   Java 8 or higher
*   Maven
*   Docker (optional, for containerization)

### specific instruction for build

To build the entire project in the correct order, run the provided PowerShell script:

```powershell
./build-all.ps1
```

This will compile and install all modules locally.

### Running Locally

1.  Start the **Discovery Server**: `cd eureka-server && mvn spring-boot:run`
2.  Start the **Config Server**: `cd config-server && mvn spring-boot:run`
3.  Start other services as needed.

## Technologies

*   **Spring Boot**: Application framework.
*   **Spring Cloud**: Distributed system patterns (Eureka, Ribbon, Feign, Hystrix, Zuul/Gateway).
*   **Spring Security OAuth2**: Security.
*   **Docker**: Containerization.

---
*Created by Rohan.*
