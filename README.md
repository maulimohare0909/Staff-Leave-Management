# Advanced Staff Leave Management System (Full project)

This repo contains:
- backend: Spring Boot application with JWT skeleton (login/register)
- frontend: React demo app that calls backend APIs
- docker-compose.yml to run MySQL + backend + frontend

How to run:
1. Build backend: mvn -f backend clean package
2. Build images: docker-compose up --build
3. Frontend will be at http://localhost:3000 and backend at http://localhost:8080
