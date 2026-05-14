# 🎓 RemindME - Academic Reminder System

RemindME is a Smart Academic Reminder System developed using Java MVC Architecture.  
The system helps students and professors manage academic activities efficiently through automated reminders, assignment tracking, quiz notifications, and secure authentication.

---

# 🚀 Features

## 👨‍🎓 Student Module
- Student Login Authentication
- View Assignments & Quizzes
- Receive Email Reminder Notifications
- Mark Tasks as Completed
- Password Reset using OTP Verification

## 👨‍🏫 Professor Module
- Professor Login Authentication
- Manage Subjects
- Add Assignments & Quizzes
- Set Task Deadlines
- Send Automated Reminder Notifications

## 👨‍💼 Admin Module
- Manage Departments
- Manage Professors
- Manage Classes
- Dashboard Overview & Analytics

---

# 🔐 Security Features

- BCrypt Password Hashing
- OTP Based Forgot Password System
- Session Management
- Role-Based Authentication
- Protected Credentials using Properties Files

---

# ⏰ Reminder Scheduler

The system uses a background scheduler thread implemented using:

- `ServletContextListener`
- Multithreading

The scheduler:
- checks pending reminders every hour
- sends email notifications
- marks overdue tasks as missed automatically

---

# 🛠️ Technologies Used

| Technology | Purpose           |
|------------|-------------------|
| Java       | Backend Logic     |
|            |                   |
| JSP        | Frontend View     |
|            |                   |
| Servlet    | Controller  Layer |     
|            |                   |
| JDBC       | Database          |
|            | Connectivity      |
             |                   |
| MySQL      | Database          |
|            |                   |
| HTML/CSS/  | UI Design         |         
| JavaScript |                   |
| Chart.js   |  Dashboard Charts |
|            |                   |
| JavaMail   | Email Sending     |               
|  API       |                   |
|            |                   |
| BCrypt     |Password Encryption|
|            |                   |
| Apache     | Server            |
|  Tomcat 9  |                   |
----------------------------------

# 📂 Project Architecture

The project follows MVC Architecture:

- **Model** → JavaBeans / POJO Classes
- **View** → JSP Pages
- **Controller** → Servlets

---

# 📸 Screenshots

## 🏠 Home Page

![Home Page](screenshots/HomePage.png)



## 👨‍💼 Admin Dashboard

![Admin Dashboard](screenshots/AdminDashboard.png)



## 👨‍🏫 Professor Dashboard

![Professor Dashboard](screenshots/ProfessorDashboard.png)



## 👨‍🎓 Student Dashboard

![Student Dashboard](screenshots/studDashboard.png)



## 🔐 OTP Verification

![OTP Verification](screenshots/verifyOTP.png)

---

# ⚙️ Setup Instructions

1. Clone the repository
2. Import project into Eclipse
3. Configure Apache Tomcat Server
4. Create MySQL Database
5. Update:
   - `db.properties`
   - `email.properties`
6. Run the project on server

---

# 👩‍💻 Developed By

## Disha Poul
- LinkedIn: https://www.linkedin.com/in/disha-poul8/
- Email: dishapoul808@gmail.com


---

# 📌 Future Enhancements

- Mobile Application Integration
- Push Notifications
- AI-based Task Prioritization
- Calendar Synchronization
- Cloud Deployment

---

# ⭐ Project Objective

The main objective of RemindME is to simplify academic communication and ensure students never miss important assignments, quizzes, or deadlines.
