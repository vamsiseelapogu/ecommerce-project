# Ecommerce Full Stack Application

## 🚀 Overview

This is a full-stack ecommerce application built using:

* Frontend: React
* Backend: Spring Boot
* Database: MySQL

## 🔐 Features

* User Registration & Login (JWT Authentication)
* Role-Based Access Control (Admin/User)
* Product Management (Admin Only)
* View Products (User & Admin)
* Google SSO Login (OAuth2)
* User Profile Management

## 👤 Roles

* Admin: Add, Update, Delete Products
* User: View Products

## ⚙️ Setup Instructions

### Backend

1. Open in Eclipse
2. Configure MySQL in application.properties
3. Run Spring Boot Application

### Frontend

1. Open in VS Code
2. Run:
   npm install
   npm start

## 🌐 API Endpoints

* POST /auth/login
* POST /auth/register
* GET /products

## 📌 Notes

* JWT is used for authentication
* Passwords are encrypted using BCrypt
