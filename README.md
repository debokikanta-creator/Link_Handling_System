# Smart Link Handling System 🔗

## Project Description
A Java-based web application that intelligently manages and analyzes URLs by automatically identifying their purpose, validating links, detecting potentially fraudulent URLs, and tracking link visits.

## Features
- Automatic link purpose classification.
- URL validation.
- Suspicious and fraudulent link detection.
- Visit count tracking.
- Add and delete links.
- Persistent file-based storage.
- Interactive web interface.

## Technologies Used
- Java
- Spring Boot
- HTML
- CSS
- JavaScript
- Maven
- Git and GitHub

## Project Structure
- `Link.java` – Link data model.
- `LinkManager.java` – Core link management and detection logic.
- `LinkController.java` – REST API endpoints.
- `LinkAppApplication.java` – Spring Boot application entry point.
- `index.html` – Website structure.
- `style.css` – Website styling.
- `script.js` – Frontend functionality.

## How to Run
1. Install Java JDK 17 and Maven.
2. Clone this repository.
3. Open the project in VS Code.
4. Run `mvn spring-boot:run`.
5. Open `http://localhost:8080` in your browser.

## Note
Fraud detection currently uses predefined suspicious URL patterns and is not a guarantee that a link is safe.
