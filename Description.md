# **UniConnect – Application Description**

UniConnect is a role-based Android mobile application designed to improve communication and coordination within an educational institution. 
The application connects Students, Lecturers, and Club Administrators through a centralized digital platform where academic announcements, activities, and club events can be posted, viewed, and managed efficiently.
Traditional communication methods like notice boards, verbal announcements, or scattered messaging groups often lead to missed updates and poor coordination. 
UniConnect solves this problem by providing a structured, real-time, and user-friendly system where all academic and extracurricular information is available in one place.
The application is developed using "Android Studio with Java", integrated with "Firebase Authentication", "Firestore Database", and "Firebase Cloud Messaging (Notifications)" to ensure secure login, real-time data synchronization, and instant update alerts.

---

# **Key Features of UniConnect**

* Secure Login and Registration (Role-Based Access)
* Student Dashboard for viewing events and academic activities
* Lecturer Dashboard for posting academic activities
* Club Admin Dashboard for creating and managing events
* Real-time Firebase database integration
* Instant push notifications for new posts
* Registration system for events and activities
* Clean and user-friendly interface

---

# **How to Use the UniConnect App**

## 🔹 1. Registration

* Open the app.
* Click on **Register**.
* Enter your Name, Email, Password.
* Select your Role (Student / Lecturer / Club Admin).
* Submit the form to create your account.

---

## 🔹 2. Login

* Enter your registered Email and Password.
* The system verifies your credentials.
* You are redirected to your respective dashboard based on your role.

---

## 🔹 3. Student Usage

After login, Students can:

* View Club Events
* View Academic Activities
* Register for events or activities
* View their profile
* Receive notifications when new events or activities are posted

Students automatically receive notifications when:

* A Club Admin posts a new event.
* A Lecturer posts a new academic activity.

---

## 🔹 4. Lecturer Usage

After login, Lecturers can:

* Post new Academic Activities
* Upload attachments (optional)
* View registered students
* Manage academic content

Lecturers receive notifications when:

* A Club Admin posts a new event.

---

## 🔹 5. Club Admin Usage

After login, Club Admins can:

* Create new Events
* Add event details and links
* View registered students
* Manage club activities

Club Admins receive notifications when:

* A Lecturer posts a new academic activity.

---

## 🔹 6. Notifications

UniConnect uses Firebase Cloud Messaging to send real-time notifications:

* When a club posts an event → Students & Lecturers are notified.
* When a lecturer posts an academic activity → Students & Club Admins are notified.

This ensures no important update is missed.

---

# **Benefits of UniConnect**

* Centralized campus communication
* Improved student participation
* Real-time updates
* Role-based structured access
* Secure and scalable cloud backend
* Easy to use and navigate

---
