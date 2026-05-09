# Pathology Mini-Module

A complete full-stack web application built for a Java Developer Intern Assignment. This project covers Test Master Setup, Test Order Creation, and Report Result Entry.

## Tech Stack
- **Backend:** Java 21, Spring Boot 3.2.x, Spring Data JPA, MySQL
- **Frontend:** Angular 17, HTML5, Vanilla CSS

## Features
1. **Test Master**: Add a new pathology test (Name, Code, Sample Type, Normal Range, Price) and search/list existing tests.
2. **Test Order**: Create lab requests for patients by selecting a test. Auto-generates a unique Order ID and lists today's orders.
3. **Result Entry**: Mark pending orders as completed by entering a result value and technician notes. View all completed test results.

## Setup Instructions

### 1. Database Configuration
Ensure MySQL is running locally on port 3306.
Create a new database for the application (optional, as Spring Boot should automatically create it via `createDatabaseIfNotExist=true`):
```sql
CREATE DATABASE pathology_db;
```
Configure your MySQL username and password in `backend/src/main/resources/application.properties`. It defaults to username `root` with no password.

### 2. Running the Backend
Navigate to the `backend` directory and run the Spring Boot application using Maven:
```bash
cd backend
mvn spring-boot:run
```
The backend will run on `http://localhost:8080`.

### 3. Running the Frontend
Navigate to the `frontend` directory, install dependencies, and start the Angular development server:
```bash
cd frontend
npm install
npm start
```
The frontend will run on `http://localhost:4200`.

## Functional Flow & Code Flow
1. **User visits the Application**: The Angular UI is loaded. It consists of three primary screens: Test Orders, Test Master, and Result Entry.
2. **Test Master Setup**: 
    - The admin uses the **Test Master** screen to register new tests in the system.
    - Angular (`TestMasterComponent`) calls the POST `/api/tests` endpoint.
    - `PathologyTestController` passes the payload to `PathologyTestService` -> `PathologyTestRepository` which saves the `PathologyTest` entity in MySQL.
3. **Lab Request Creation**: 
    - The receptionist creates a new order in the **Test Orders** screen for a patient, selecting an existing test from the dropdown.
    - Angular (`TestOrderComponent`) sends a POST `/api/orders` request with the patient details and selected `testId`.
    - `TestOrderService` fetches the `PathologyTest` entity by ID, creates a new `TestOrder` with a `PENDING` status, generates a unique `orderNumber`, and saves it.
4. **Result Entry**: 
    - The technician navigates to the **Result Entry** screen. Pending orders are listed on the left.
    - The technician clicks an order, fills out the `resultValue` and `technicianNotes`, and submits the form.
    - Angular calls PUT `/api/orders/{id}/result`.
    - `TestOrderService` updates the result fields and changes the status to `COMPLETED`.
    - The UI refreshes, moving the order from the "Pending Orders" list to the "Completed Results" list.
