# Rewards Saga Application

## Overview
This project implements a distributed transaction using Saga pattern
within a single Spring Boot application using Spring Events.

## Technologies
- Spring Boot
- H2 Database
- Swagger
- JUnit
- Maven

## How to Run
mvn clean install
mvn spring-boot:run

## API
POST /transactions

Sample Request:
{
"customerId": 1,
"amount": 120
}

## H2 Console
http://localhost:8080/h2-console

