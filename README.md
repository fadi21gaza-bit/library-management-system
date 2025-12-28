# Library Management System (Java + Docker)

## Description
A console-based Library Management System built using Java.  
The project is containerized using Docker to ensure easy setup and portability.

## Technologies Used
- Java 17
- Docker
- GitHub

## Features
- Add books
- Register members
- Borrow and return books
- View transactions

## How to Run the Project

### Build Docker Image
Open a terminal in the project directory and run:
```bash
docker build -t library-management-system .
```
### Run the Application
After building the image, start the container with:
```bash
docker run -it library-management-system
 ```
