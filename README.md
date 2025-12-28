# Geospatial Application

This is a Spring Boot application designed to manage geographical locations. It provides a web interface for users to view and interact with location data on a map.

## Project Structure

```
geospatial-app
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── example
│   │   │           └── app
│   │   │               ├── Application.java
│   │   │               ├── controllers
│   │   │               │   └── MainController.java
│   │   │               ├── models
│   │   │               │   └── Location.java
│   │   │               ├── repositories
│   │   │               │   └── LocationRepository.java
│   │   │               └── services
│   │   │                   └── LocationService.java
│   │   └── resources
│   │       ├── application.properties
│   │       ├── static
│   │       │   ├── css
│   │       │   │   └── style.css
│   │       │   └── js
│   │       │       └── map.js
│   │       └── templates
│   │           └── index.html
│   └── test
│       └── java
│           └── com
│               └── example
│                   └── app
│                       └── ApplicationTests.java
├── .github
│   └── workflows
│       └── ci.yml
├── pom.xml
└── README.md
```

## Setup Instructions

1. **Clone the repository**:
   ```bash
   git clone <repository-url>
   cd geospatial-app
   ```

2. **Build the project**:
   ```bash
   mvn clean install
   ```

3. **Run the application**:
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**:
   Open your web browser and navigate to `http://localhost:8080`.

## Features

- View geographical locations on a map.
- Add, update, and delete location data.
- Responsive design with a user-friendly interface.

## Technologies Used

- Spring Boot
- Thymeleaf
- Leaflet.js
- PostgreSQL (or any other configured database)

## Contributing

Contributions are welcome! Please open an issue or submit a pull request for any enhancements or bug fixes.