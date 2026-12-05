# Address Book Application

## Overview

The Address Book Application is a Spring Boot-based REST API that allows users to manage contact information. It supports CRUD (Create, Read, Update, Delete) operations for storing and managing contacts.

The application follows a layered architecture consisting of Controller, DTO, Model, and Service layers. It uses RESTful APIs to handle HTTP requests and responses.

## Technologies Used

- **Language:** Java
- **Framework:** Spring Boot
- **Build Tool:** Maven
- **Testing:** JUnit 5, Mockito, Spring Boot Test, MockMvc
- **API Architecture:** REST API
- **Data Storage:** In-memory ArrayList

## Features

1. **Create Contact:** Add a new contact with name and phone number.
2. **Get All Contacts:** Retrieve the complete list of saved contacts.
3. **Get Contact by ID:** Retrieve a specific contact using its unique ID.
4. **Update Contact:** Modify the name and phone number of an existing contact.
5. **Delete Contact:** Remove a contact using its unique ID.

## Project Structure

```text
src
├── main
│   ├── java
│   │   └── com.example.addressbookapp
│   │       ├── controller
│   │       │   └── AddressBookController.java
│   │       ├── dto
│   │       │   └── AddressBookDTO.java
│   │       ├── model
│   │       │   └── AddressBookData.java
│   │       ├── service
│   │       │   └── AddressBookService.java
│   │       └── AddressBookAppApplication.java
│   └── resources
│
└── test
    └── java
        └── com.example.addressbookapp
            ├── controller
            │   └── AddressBookControllerTest.java
            ├── dto
            │   └── AddressBookDTOTest.java
            ├── model
            │   └── AddressBookDataTest.java
            ├── service
            │   └── AddressBookServiceTest.java
            └── AddressBookAppApplicationTests.java
```

## REST API Endpoints

Base URL: `http://localhost:8080/addressbook`

| HTTP Method | Endpoint | Description | Response |
|---|---|---|---|
| GET | `/` | Get all contacts | 200 OK |
| GET | `/get/{id}` | Get contact by ID | 200 OK / 404 Not Found |
| POST | `/create` | Create a new contact | 201 Created |
| PUT | `/update/{id}` | Update an existing contact | 200 OK / 404 Not Found |
| DELETE | `/delete/{id}` | Delete a contact | 204 No Content / 404 Not Found |

## Sample JSON Request

### Create Contact

**POST** `/addressbook/create`

```json
{
    "name": "Navya",
    "phoneNumber": "9876543210"
}
```

### Sample JSON Response

```json
{
    "id": 1,
    "name": "Navya",
    "phoneNumber": "9876543210"
}
```

## Application Architecture

The application follows a layered architecture:

- **Controller Layer:** Handles incoming HTTP requests, maps API endpoints, and returns HTTP responses.
- **DTO Layer:** Transfers contact information between the client and application.
- **Model Layer:** Represents contact data with ID, name, and phone number.
- **Service Layer:** Implements business logic for creating, retrieving, updating, and deleting contacts.

## Testing

JUnit 5 and Mockito are used to test the application.

Testing covers:

- Constructor, getter, and setter methods.
- Contact creation and retrieval.
- Contact updates and deletion.
- Valid and invalid contact IDs.
- REST API endpoints and HTTP response status codes.
- Spring Boot application context loading.

### Run Tests

```bash
mvn test
```

## How to Run the Application

**1. Clone the repository**

```bash
git clone <repository-url>
```

**2. Navigate to the project directory**

```bash
cd AddressBookApp
```

**3. Build the project**

```bash
mvn clean install
```

**4. Run the application**

```bash
mvn spring-boot:run
```

**5. Access the application**

```text
http://localhost:8080/addressbook/
```

## Note

The application currently uses an in-memory ArrayList for storing contacts. Contact information is not persisted in a database and will be lost when the application restarts.

## Learning Outcomes

- Understanding Spring Boot application structure.
- Implementing RESTful APIs.
- Working with HTTP methods and status codes.
- Understanding Controller-Service-Model architecture.
- Using DTOs for data transfer.
- Implementing CRUD operations.
- Writing unit and controller tests using JUnit 5 and Mockito.

---

**Project:** Address Book Application  
**Framework:** Spring Boot  
**Language:** Java
