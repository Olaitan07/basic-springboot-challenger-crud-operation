🚀 Challenger API (Spring Boot)

A simple CRUD REST API built with Spring Boot using an in-memory list instead of a database.
This mini-project is perfect for learning:

Controllers

Services

Request Mapping

JSON request/response

CRUD operations

ResponseEntity best practices

Features

✔ Get all challengers
✔ Add a new challenger
✔ Find challenger by month
✔ Update challenger by ID
✔ Delete challenger by ID
✔ In-memory storage (no database required)

Tech Stack

Java 21

Spring Boot (Web)

Maven

IntelliJ IDEA

Postman (for testing)

📁 Project Structure
src/main/java/com.example.demo
│
├── controller
│   └── ChallengerController.java
│
├── service
│   └── ChallengerService.java
│
├── model
│   └── Challenger.java
│
└── DemoApplication.java

🔗 API Endpoints
GET all challengers
GET /api/v1/challengers

POST create new challenger
POST /api/v1/challengers


Body Example

{
  "month": "February",
  "description": "Studying Spring Boot"
}

GET challenger by month
GET /api/v1/challengers/{month}

PUT update challenger
PUT /api/v1/challengers/{id}


Body Example

{
  "month": "March",
  "description": "Updated challenge description"
}

DELETE challenger
DELETE /api/v1/challengers/{id}

▶️ How to Run

Clone the project:

git clone https://github.com/YOUR_USERNAME/challenger-api.git


Open in IntelliJ IDEA

Run the main class:

DemoApplication.java


Test with Postman .

📝 Future Improvements

Replace in-memory list with a real database (PostgreSQL)

Add DTOs & ModelMapper

Add validation (@NotNull, @Size)

Add global exception handling
