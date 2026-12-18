Student Result Management System

A backend application developed using Java and Spring Boot to manage students, subjects, teachers, and academic results.

Technologies Used

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- MySQL
- JWT Authentication
- Maven
- JUnit 5
- Mockito
- Postman

Features

Authentication and Authorization

- User registration and login.
- JWT-based authentication.
- Role-based access for Admin, Teacher, and Student.

Student Management

- Add and manage student records.
- Store student details.

Subject Management

- Create and manage subjects.
- Assign subjects to teachers.
- Teachers can view their assigned subjects.

Result Management

- Teachers can enter marks for students in their assigned subjects.
- Prevent duplicate results.
- Validate marks against maximum marks.
- Update and publish results.
- Students can view their own published results.

Result Calculation

- Calculate total marks.
- Calculate percentage.
- Calculate GPA using a 10-point grading system.
- Determine PASS/FAIL status.

Testing

JUnit 5 and Mockito are used for unit testing.

The current test suite covers:

- Valid marks.
- Invalid marks.
- Duplicate result prevention.
- Result publishing.
- GPA and report calculation.
- Negative marks validation.

Current result: 6 unit tests passed.

Project Structure

The application follows a layered architecture:

- Entity
- Repository
- Service
- Controller
- DTO
- Config
- Security

Setup and Installation

1. Clone this repository.
2. Open the project in IntelliJ IDEA.
3. Configure your MySQL database.
4. Configure database credentials and JWT secrets locally.
5. Run the Spring Boot application.
6. Test the APIs using Postman.

API Base URL

"http://localhost:8081"

Future Improvements

- Integration testing.
- Deployment.
- API documentation using Swagger.
- Improved exception handling.

Author

Developed as a Java Spring Boot backend project.
