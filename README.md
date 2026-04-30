# 🏥 Hospital Management System

A backend-based Hospital Management System developed using **Java, Spring Boot, Spring Data JPA, and MySQL**.
This project provides RESTful APIs to manage patients, doctors, and appointments efficiently.

---

## 🚀 Features

* 👨‍⚕️ Manage Doctors (Create, View, Delete)
* 🧑‍🤝‍🧑 Manage Patients (Create, View, Delete)
* 📅 Book Appointments between Doctor & Patient
* 🔗 Entity Relationships using Hibernate (One-to-Many, Many-to-One)
* ⚙️ Layered Architecture (Controller → Service → Repository)
* 🛡️ Global Exception Handling
* 🧪 API Testing using Postman

---

## 🛠️ Tech Stack

* **Java**
* **Spring Boot**
* **Spring Data JPA (Hibernate)**
* **MySQL**
* **Maven**
* **Postman**

---

## 📂 Project Structure

```
com.hospital
 ├── controller        // Handles API requests
 ├── service           // Business logic
 ├── repository        // Database interaction
 ├── entity            // Database entities
 ├── exception         // Global exception handling
 └── HospitalManagementSystemApplication.java
```

---

## 🔄 API Endpoints

### 👨‍⚕️ Doctor APIs

* `POST /doctors` → Create doctor
* `GET /doctors` → Get all doctors
* `GET /doctors/{id}` → Get doctor by ID
* `DELETE /doctors/{id}` → Delete doctor

### 🧑 Patient APIs

* `POST /patients` → Create patient
* `GET /patients` → Get all patients
* `GET /patients/{id}` → Get patient by ID
* `DELETE /patients/{id}` → Delete patient

### 📅 Appointment APIs

* `POST /appointments` → Book appointment

Example Request:

```json
{
  "doctorId": 1,
  "patientId": 1,
  "appointmentDate": "2026-05-01"
}
```

---

## 🧩 Entity Relationships

* One Doctor → Many Appointments
* One Patient → Many Appointments
* Appointment → Linked with Doctor & Patient

---

## ⚙️ Setup Instructions

1. Clone the repository

```
git clone https://github.com/shamsraza01/Hospital-Management-System.git
```

2. Open project in IDE (IntelliJ / Eclipse)

3. Configure MySQL in `application.properties`

```
spring.datasource.url=jdbc:mysql://localhost:3306/hospital_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

4. Run the application

```
mvn spring-boot:run
```

---

## 🧪 Testing

* Use **Postman** to test APIs
* Verify CRUD operations for doctors, patients, and appointments

---

## 🎯 Learning Outcomes

* Understanding of REST API development using Spring Boot
* Implementation of layered architecture
* Hands-on experience with JPA & Hibernate
* Database relationship mapping
* Exception handling in backend applications

---

## 📌 Future Improvements

* Add DTO layer for better API design
* Implement JWT Authentication 🔐
* Add Swagger API documentation
* Pagination & Sorting
* Frontend integration (React / Angular)

---

## 👤 Author

**Shams Raza**
📧 [shamsrazahdn@gmail.com](mailto:shamsrazahdn@gmail.com)
🔗 https://github.com/shamsraza01

---

## ⭐ If you like this project

Give it a ⭐ on GitHub!
