# RESTful API – Java

A simple RESTful API built using **Java, JAX-RS (Jersey), Maven, and Apache Tomcat**. This project demonstrates the fundamentals of REST API development, including handling HTTP requests and returning data in JSON and XML formats.

## 🚀 Technologies Used

- **Java** – Backend programming language
- **JAX-RS (Jersey)** – REST API implementation
- **Maven** – Dependency and project management
- **Apache Tomcat** – Web application server
- **JSON & XML** – Data exchange formats
- **Eclipse IDE** – Development environment

## 📌 Features

- Create and manage student records.
- Retrieve all students.
- Retrieve a student by ID.
- Add new student records.
- Update existing student records.
- Delete student records.
- Support for JSON and XML responses.

## 📂 Project Structure

```text
RestfulAPI/
│
├── src/main/java/
│   └── com/samarpan/
│       └── demorest/
│           ├── Student.java
│           ├── StudentResource.java
│           └── StudentRepository.java
│
├── src/main/webapp/
│   └── WEB-INF/
│       └── web.xml
│
├── pom.xml
└── README.md
```

## 🔗 API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/students` | Get all students |
| GET | `/students/{id}` | Get student by ID |
| POST | `/students` | Add a new student |
| PUT | `/students` | Update student |
| DELETE | `/students/{id}` | Delete student |

## 📦 Data Format

Example JSON response:

```json
{
  "id": 1,
  "name": "Samarpan Bhujel",
  "age": 18
}
```

Example XML response:

```xml
<student>
    <id>1</id>
    <name>Samarpan Bhujel</name>
    <age>18</age>
</student>
```

## ⚙️ How to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/YOUR_USERNAME/YOUR_REPOSITORY.git
   ```

2. Open the project in Eclipse IDE.

3. Make sure Maven dependencies are downloaded.

4. Configure Apache Tomcat.

5. Run the project on the server.

6. Access the API using Postman or your browser.

## 🎯 Learning Objectives

This project is part of my journey into Java Backend Development.

Through this project, I am learning:

- RESTful API architecture.
- HTTP methods (GET, POST, PUT, DELETE).
- JAX-RS annotations.
- Handling path parameters.
- JSON and XML serialization.
- Maven dependency management.
- Client-server communication.