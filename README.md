This project is a backend implementation of a simplified expense sharing application.



It allows users to create groups, add shared expenses, and track balances to clearly understand who owes whom.



The focus of this project is backend system design, REST API development, and correct business logic implementation.


Features Implemented



* Create users
* Create groups with multiple users
* Add shared expenses to a group
* Equal split of expenses
* Track balances showing who owes whom



Technology Stack



* Java 17
* Spring Boot
* Spring Data JPA
* H2 In-Memory Database
* Maven
* Postman for API testing



How to Run



1. Open the project in VS Code or IntelliJ
2. Run the application using Maven
3. The server starts at http://localhost:8080



API Flow (Test Order)



1. Create Users

POST /users

Example body:

{ "name": "Alice" }



2\. Create Group

POST /groups

Example body:

{

"name": "Trip Group",

"members": \[ { "id": 1 }, { "id": 2 } ]

}



3\. Add Expense

POST /expenses/1

Example body:

{

"totalAmount": 1000,

"paidBy": 1,

"splitType": "EQUAL"

}



4\. View Balances

GET /expenses/balances



Example response:

{

"2": 500.0

}



This means User 2 owes 500 to User 1.



Screenshots



Screenshots of successful API execution using Postman are available in the screenshots folder.



Conclusion



This project demonstrates clean backend architecture, RESTful API design, and practical implementation of an expense sharing system. The application satisfies all the requirements mentioned in the assignment and is easily extensible for future enhancements.

