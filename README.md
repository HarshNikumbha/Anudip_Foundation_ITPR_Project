# 🚗 Vehicle Service Record System

## 📘 Overview
A simple Java + MySQL command-line project that allows a vehicle service center to manage customer vehicle records.

## 🧩 Features
- Add new vehicle service records
- Display all service records
- Update service date or status
- Delete completed records
- Uses JDBC connectivity with MySQL

## 🛠️ Technologies
- Java (JDK 17 or above)
- MySQL
- JDBC
- VS Code / IntelliJ

## ⚙️ Database Setup
```sql
CREATE DATABASE servicedb;
USE servicedb;
CREATE TABLE vehicles (
    id INT PRIMARY KEY,
    owner_name VARCHAR(50),
    vehicle_model VARCHAR(50),
    service_date DATE,
    status VARCHAR(20)
);
