"full stack ineractive To-Do List Application
A modern ,interactive to-Do List Application using Java Spring Boot,thymeleaf,and MySQL .This project demonstrates a complete CRUD (create,read,update,delete) workflow with a responsive web interface.
Tech Stack
Backend: Java 17+,Spring Boot 3.x
Database:MySQL
Frontend:thymeleaf,HTML5,CSS3(Flexbox & FontAwesome Icons)
Tools:Spring Data JPA,Lombok,Maven

Key Features
Task Management:Add new tasks and delete existing ones.
Interactine UI:Toggle task completion with a du=ynamic checkbox icon and strike-through styling.
Persistance:All data is stored securelyin MySQL database.
Respomsive Design:Clean,centered card layout with hover effects.

How to run locally
1.Database Setup
Create database named 'todoapp' in MySQL and run the following :
```sql
CREATE TABLE task(
id BIGINT NOT NULL
AUTO_INCREMENT,title VARCHAR(255) NOT NULL;
completed BOOLEAN DEFAULT FALSE,PRIMARY KEY(id)
);
