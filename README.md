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
 # Library Management System (Dockerized)

The project is containerized using Docker and deployed to a VPS.

---

## Requirements
- Docker
- Git

---

## Build and Run Locally

```bash
docker build -t library-management-system:latest .
docker run -it library-management-system:latest
 ```

### Build Docker Image
```bash
docker build -t fadysalama21/library-management-system:latest .
 ```
 ### Run the Container
 ```bash
docker run -it fadysalama21/library-management-system:latest
 ```
 ### Production Deployment

The application is deployed on a VPS using Docker via ClawCloud AppLaunchpad.
The Docker image is pulled directly from Docker Hub and executed inside a container.

### Production URL

This project is a console-based application and does not expose a web interface.
Successful deployment is verified through Docker container logs showing the running system menu.
