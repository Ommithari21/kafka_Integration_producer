# Kafka Producer Service

A Spring Boot microservice that receives order requests through a REST API and publishes them to a Kafka topic.

## Features

* REST API for creating orders
* Kafka message publishing
* JSON message serialization
* Spring Boot based microservice

## Tech Stack

* Java
* Spring Boot
* Apache Kafka
* Spring Kafka
* Maven

## Project Structure

```text
src
├── Controller
│   └── ProducerController
├── Entity
│   └── Order
├── Producer_service
│   └── KafkaProducerService
└── resources
    └── application.properties
```

## API Endpoint

### Create Order

```http
POST /orders
```

### Request Body

```json
{
  "id": "101",
  "product_name": "Laptop",
  "quantity": 2,
  "price": 50000
}
```

### Response

```text
order send to the kafka101
```

## Sample Request

```bash
curl -X POST http://localhost:8080/orders \
-H "Content-Type: application/json" \
-d '{
"id":"101",
"product_name":"Laptop",
"quantity":2,
"price":50000
}'
```

## Kafka Flow

```text
Client
   │
   ▼
REST API
   │
   ▼
Producer Service
   │
   ▼
Kafka Topic
```

## Run Locally

```bash
mvn clean install
mvn spring-boot:run
```

The service starts on:

```text
http://localhost:8080
```

## Purpose

This service is responsible only for publishing order messages to Kafka. Message processing and database storage are handled by the Consumer Service.
