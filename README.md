# Dog Breeds Portal

A Spring Boot-based web application showcasing different dog breeds with a modern, clean UI.

## Tech Stack

- **Java 17**
- **Spring Boot 3.3.0** (Spring MVC)
- **Thymeleaf** (Template Engine)
- **HTML5 & CSS3** (Frontend)
- **Maven** (Build Tool)
- **Docker** (Containerization)

## Features

- Displays a list of popular dog breeds.
- Responsive card layout with images and descriptions.
- Modern UI with hover effects.
- Dockerized for easy deployment.

## Folder Structure

```
Dogs_Portal/
├── src/
│   ├── main/
│   │   ├── java/com/dogportal/
│   │   │   ├── controller/      # Web Controllers
│   │   │   ├── model/           # Data Models
│   │   │   └── DogPortalApplication.java
│   │   └── resources/
│   │       ├── static/css/      # CSS Styles
│   │       ├── templates/       # Thymeleaf Templates
│   │       └── application.properties
├── Dockerfile                  # Docker Multi-stage Build
├── docker-compose.yml          # Docker Compose Configuration
├── pom.xml                     # Maven Dependencies
└── README.md                   # Project Documentation
```

## How to Run Locally

1.  **Prerequisites:** Java 17, Maven.
2.  **Clone the repository:**
    ```bash
    git clone https://github.com/yourusername/dog-breeds-portal.git
    cd dog-breeds-portal
    ```
3.  **Build the application:**
    ```bash
    mvn clean install
    ```
4.  **Run the application:**
    ```bash
    mvn spring-boot:run
    ```
5.  **Access the app:**
    Open your browser and go to `http://localhost:3020`.

## How to Run with Docker

1.  **Build the Docker image:**
    ```bash
    docker build -t dog-portal .
    ```
2.  **Run the container:**
    ```bash
    docker run -p 3020:3020 dog-portal
    ```

## How to Run with Docker Compose

1.  **Start the service:**
    ```bash
    docker-compose up --build -d
    ```
2.  **Stop the service:**
    ```bash
    docker-compose down
    ```

## Application URL

- Local: [http://localhost:3020](http://localhost:3020)
