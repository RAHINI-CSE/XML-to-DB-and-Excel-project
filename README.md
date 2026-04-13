# 🚀 XML to Database and Excel Report - Spring Boot Project

## 📌 Project Description

This project demonstrates how to parse data from an XML file, convert it into a Java object, store it in a MySQL database, and generate an Excel report from the stored data. It also provides REST API endpoints to interact with the system.

---

## 🎯 Features

* 📄 Parse XML file and extract data
* 🔁 Convert XML data to Java Object
* 💾 Store data in MySQL database
* 📊 Generate Excel report using Apache POI
* 🌐 REST API endpoints for data operations
* 📥 Download Excel file from UI / API

---

## 🛠️ Technologies Used

* Java 17
* Spring Boot
* Spring Data JPA
* MySQL
* Apache POI
* Maven
* Lombok

---

## 📁 Project Structure

```
xmlproject
│
├── controller        # REST Controllers
├── service           # Business Logic
├── repository        # Database Access
├── entity            # Entity Classes
├── util              # Utility Classes (XML Parsing)
│
├── resources
│   ├── application.properties
│   └── sample.xml
│
└── pom.xml
```

---

## ⚙️ Setup Instructions

### 1️⃣ Prerequisites

* Install Java 17
* Install MySQL Server & MySQL Workbench
* Install Maven
* IDE (Eclipse / IntelliJ)

---

### 2️⃣ Database Setup

```sql
CREATE DATABASE xml_project;
```

---

### 3️⃣ Configure application.properties

```
spring.datasource.url=jdbc:mysql://localhost:3306/xml_project
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### 4️⃣ Run the Application

* Open project in IDE
* Run `XmlprojectApplication.java`

---

## 🔌 API Endpoints

### 📌 Load XML Data and Save to DB

```
POST /user/load
```

### 📌 Get All Users

```
GET /user
```

### 📌 Export Data to Excel

```
GET /user/export
```

---

## 🔄 Project Flow

```
XML File → Parse → Java Object → Save to Database → Fetch → Generate Excel → Download
```

---

## 📊 Sample XML Format

```xml
<user>
    <id>1</id>
    <name>Rahini</name>
    <email>rahini@example.com</email>
</user>
```

---

## 📷 Screenshots 

* ✅ Postman API Response
* <img width="975" height="616" alt="image" src="https://github.com/user-attachments/assets/ca5d206c-a853-4457-b10e-d56445ce6e60" />

* ✅ MySQL Database Table
* <img width="969" height="515" alt="image" src="https://github.com/user-attachments/assets/c9710103-2588-418b-afa5-eefd5a9383ae" />

* ✅ Excel Output File
<img width="1356" height="538" alt="image" src="https://github.com/user-attachments/assets/5d9f2d9c-9381-4de9-94be-fedb074b48aa" />
 

---

## 💡 Key Concepts Covered

* Object-Oriented Programming (OOP)
* XML Parsing (DOM Parser)
* Spring Boot Architecture
* REST API Development
* Database Integration (JPA/Hibernate)
* File Handling (Excel Generation)

---

## ▶️ How to Test

1. Run the application
2. Open Postman
3. Call API:

   ```
   POST http://localhost:8080/user/load
   ```
4. Check MySQL database
5. Call export API to download Excel

---

## 📌 Future Enhancements

* Parse multiple XML records
* Add UI dashboard
* Add validation & exception handling
* Support multiple file uploads

---

## 👩‍💻 Author

* Rahini K

---

## ⭐ Conclusion

This project provides a complete hands-on implementation of integrating XML processing, database operations, and Excel report generation using Spring Boot. It is useful for understanding real-world backend development concepts.

---
