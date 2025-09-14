📌 Leads Management System

A web-based CRM application built with Java & Spring Boot to streamline the sales pipeline, manage leads, track progress, and improve lead-to-client conversion efficiency. The system provides role-based access control, analytics, and reporting to support Super Admin, Admin, and Employee workflows.

🚀 Features

Role-Based Access Control (RBAC): Super Admin, Admin, and Employee roles secured with Spring Security & JWT.

Lead Assignment & Tracking: Assign leads, track progress, and update status through multiple pipeline stages.

Sales Pipeline Management: Leads move from New → Assigned → In Progress → Won/Lost → Client.

Client Management: Successfully closed deals are moved automatically into the client database.

Analytics & Reporting: Monitor lead conversion rates, employee performance, and pipeline history.

RESTful APIs & UI: Backend powered by Spring Boot & REST APIs, frontend with Thymeleaf templates.

Database Persistence: Data stored using Hibernate (JPA) with MySQL/PostgreSQL support.

🛠️ Tech Stack

Programming: Java, Spring Boot, Spring Security, Hibernate (JPA)

Frontend: Thymeleaf, HTML, CSS, JS

Database: MySQL / PostgreSQL

Build Tools: Maven / Gradle

DevOps & Deployment (optional): Docker, Kubernetes, Jenkins, GitHub Actions, AWS, Terraform, Ansible

Monitoring & Logging: Prometheus, Grafana, Kibana

⚙️ Installation & Setup

Clone the repository

git clone https://github.com/durganandgit/leads-management-system.git
cd leads-management-system


Configure Database

Update src/main/resources/application.properties with your MySQL credentials:

spring.datasource.url=jdbc:mysql://localhost:3306/leads
spring.datasource.username=leads_User
spring.datasource.password=Leads123!


Build & Run (Maven)

./mvnw clean package
java -jar target/*.jar


Access the Application

App will be running at: http://localhost:8080

Default roles: Super Admin / Admin / Employee

📊 Database Schema

Tables: leads, deals, users, clients

Relations:

Leads assigned to employees

Leads can be converted into deals

Won deals are transferred to clients table

🔐 Authentication

Spring Security + JWT used for authentication and authorization.

Role-based access ensures only authorized users can perform specific actions.

📈 Future Enhancements

Integration with third-party CRMs (e.g., Salesforce, HubSpot)

Real-time dashboards with WebSockets

Email/SMS notifications for lead updates

🤝 Contributing

Pull requests are welcome! For major changes, please open an issue first to discuss your idea.

📄 License

This project is licensed under the MIT License.
