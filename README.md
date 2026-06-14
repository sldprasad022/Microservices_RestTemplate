# Spring Boot Microservices Demo

## Project Overview

This project demonstrates communication between multiple Spring Boot microservices using `RestTemplate`.

### Services

* **BookMyShow Service** - Main service
* **Notification Service** - Sends notification
* **Paytm Service** - Handles payment process

---

## API Flow

```text
Client
   |
   v
BookMyShow Service
   |
   +--> Notification Service
   |
   +--> Paytm Service
```

When the `/book` API is called, the BookMyShow Service invokes the Notification Service and Paytm Service, then returns the combined response.

---

## Technologies Used

* Java
* Spring Boot
* REST APIs
* RestTemplate
* Maven

---

## Endpoints

### Notification Service

```http
GET /notification/send
```

Response:

```text
Mail Notification
```

### Paytm Service

```http
GET /paytm/pay
```

Response:

```text
Payment Process
```

### BookMyShow Service

```http
GET /book
```

Response:

```text
Mail Notification Payment Process
```

---

## How to Run

1. Start Notification Service.
2. Start Paytm Service.
3. Start BookMyShow Service.
4. Open:

```http
http://localhost:8080/book
```

---

## Purpose

This project was built to learn:

* Spring Boot Microservices
* Service-to-Service Communication
* REST API Development
* RestTemplate Usage
