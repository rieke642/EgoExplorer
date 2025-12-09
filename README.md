# EgoExplorer – Web Application for Personality Tests

## Overview

EgoExplorer is a web-based platform for creating and taking personality tests. Users can register, complete tests, and receive results based on a point-scoring system. In addition, users can create their own tests and define questions with answer options linked to specific personality types

## Technologies

* **Java RMI** – Enables distributed communication between client and server.
* **PostgreSQL** – Stores user data, tests, and results.
* **Jakarta Servlet API** – Handles the web interface and HTTP requests/responses.
* **Apache Tomcat** – Serves as the servlet container running the web application.

## Project Structure

### **`java/`** – Core application logic

* **`action`** – Logic for operations such as password hashing.
* **`database`** – Database access layer for PostgreSQL.
* **`entities`** – Data models such as tests, questions, and personality types.
* **`server`** – RMI server implementation for client–server communication.
* **`servlets`** – HTTP request/response handling for the web interface.

### **`webapp/`** – User interface

Includes JSP pages, static assets, and UI resources.

### **`resources/`**

Contains SQL scripts for creating database tables and inserting initial data.

## Setup Instructions

### **1. Install PostgreSQL**

Download and install PostgreSQL from the official website.

### **2. Create the Database**

In the PostgreSQL terminal (`psql`), run:

```sql
DO $$
BEGIN
   IF NOT EXISTS (SELECT FROM pg_catalog.pg_user WHERE usename = 'ee_user') THEN
      CREATE USER ee_user WITH PASSWORD 'ee_password';
   END IF;
END
$$;

CREATE DATABASE ee_db;
GRANT ALL PRIVILEGES ON DATABASE ee_db TO ee_user;

\c ee_db ee_user

\i create_tables.sql
\i insert_testdata.sql
```

### **3. Insert Example Data**

Run the script `insert_testdata.sql` to load sample tests and initial content.

### **4. Install Apache Tomcat**

Download and install Tomcat from the official website.

### **5. Configure Tomcat in your IDE**

* Add Tomcat as an application server.
* Set the startup URL to:
  `http://localhost:8080/EgoExplorer_war/login.jsp`

### **6. Start the RMI Server**

Run the `EEServer` class to start the RMI backend.

### **7. Start the Tomcat Server**

Launch Tomcat to run the web application.