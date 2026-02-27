# Employee Management System (Spring Boot)

## Project Overview
This is a Spring Boot REST API project for managing employee data.  
It performs CRUD operations such as Create, Read, Update, and Delete employees.

## Developed By
Gurubabu Dattam  
Java Full Stack Developer

GitHub: https://github.com/gurubabU-dattam

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- REST API
- Postman

## Features
- Add Employee
- Get All Employees
- Get Employee by ID
- Update Employee
- Delete Employee

## API Endpoints

POST    /employee/save  
GET     /employee/getAll  
GET     /employee/{id}  
PUT     /employee/update/{id}  
DELETE  /employee/delete/{id}  

## How to Run

1. Clone the project
git clone https://github.com/gurubabU-dattam/Employee_management_System.git

2. Open in STS / IntelliJ / Eclipse

3. Configure MySQL in application.properties

4. Run the Spring Boot main class

5. Test APIs using Postman

## Sample JSON

{
  "name": "Ravi",
  "email": "ravi@gmail.com",
  "salary": 30000
}

## Future Enhancements
- Exception Handling
- Validation
- React Frontend
- Spring Security

If you like this project, give a ⭐ on GitHub.
