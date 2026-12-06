<div align="center">

<img src="library-animation.svg" alt="Enterprise Library Management System animation" width="100%"/>

# 🚀 Enterprise Library Management System

**A full-stack digital library built with Spring Boot, React and OAuth2 — with fines, subscriptions, waiting queues and real payments.**

![Java](https://img.shields.io/badge/Java-17+-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-6DB33F?logo=springboot&logoColor=white)
![React](https://img.shields.io/badge/React-Vite-61DAFB?logo=react&logoColor=black)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?logo=mysql&logoColor=white)
![Razorpay](https://img.shields.io/badge/Payments-Razorpay-0C2451?logo=razorpay&logoColor=white)
![License](https://img.shields.io/badge/license-MIT-blue)

</div>

---

## 📖 About

Most student projects stop at CRUD. This one simulates a real digital library: automatic fine calculation, reservation queues, recurring membership plans and real-money payments, all behind role-based security.

## ✨ Features

### 🔐 Authentication & Security
- **Google OAuth2** one-click login
- **JWT** stateless session management
- **RBAC** with separate **Admin** and **User** panels
- **Protected routes** on the frontend (React Private Routes)

### 📚 Book & Inventory Management
- **Bulk book upload** (batch processing)
- **Copy tracking**: total copies vs available copies
- **Soft delete** so books are marked inactive, never lost
- **ISBN validation** to prevent duplicate entries

### 💳 Payments & Finance (Razorpay)
- **Fine payments**: late returns are fined per day, and borrowing is blocked until the fine is paid
- **Membership plans** (Gold / Silver) with expiry and auto-renewal logic
- **Transaction history** with success, failure and retry handling
- **Webhooks and payment verification**

### ⏳ Reservations & Queue
- **Waiting list** with live position (#1, #2 …)
- **Auto-notification** to the next user when a book is returned
- **Concurrency handling** so two users can't grab the last copy at once

### 🔄 Lending Lifecycle
- **Checkout validation**: active plan, no overdue fines, borrow limit not reached
- **Scheduler** that auto-marks overdue books
- **Renewals** only when nobody is waiting

### 📊 Analytics Dashboard
- Monthly **revenue** charts
- **User growth** tracking
- **Book popularity** by genre

## 🛠️ Tech Stack

### Backend
| Technology | Purpose |
|---|---|
| ![Java](https://img.shields.io/badge/Java%2017+-ED8B00?logo=openjdk&logoColor=white) | Core language |
| ![Spring Boot](https://img.shields.io/badge/Spring%20Boot%203-6DB33F?logo=springboot&logoColor=white) | Application framework |
| ![Spring Security](https://img.shields.io/badge/Spring%20Security%206-6DB33F?logo=springsecurity&logoColor=white) | Authentication & authorization |
| ![JWT](https://img.shields.io/badge/JWT-000000?logo=jsonwebtokens&logoColor=white) | Stateless tokens |
| ![OAuth2](https://img.shields.io/badge/OAuth2-Google%20Login-4285F4?logo=google&logoColor=white) | Social login |
| ![Hibernate](https://img.shields.io/badge/Hibernate%20/%20JPA-59666C?logo=hibernate&logoColor=white) | ORM |
| ![MySQL](https://img.shields.io/badge/MySQL%208-4479A1?logo=mysql&logoColor=white) | Database |
| ![Maven](https://img.shields.io/badge/Maven-C71A36?logo=apachemaven&logoColor=white) | Build tool (plus Lombok) |

### Frontend
| Technology | Purpose |
|---|---|
| ![React](https://img.shields.io/badge/React-61DAFB?logo=react&logoColor=black) ![Vite](https://img.shields.io/badge/Vite-646CFF?logo=vite&logoColor=white) | UI framework and build tool |
| ![Redux](https://img.shields.io/badge/Redux%20Toolkit-764ABC?logo=redux&logoColor=white) | State management |
| ![React Router](https://img.shields.io/badge/React%20Router-CA4245?logo=reactrouter&logoColor=white) | Routing and private routes |
| ![Axios](https://img.shields.io/badge/Axios-5A29E4?logo=axios&logoColor=white) | HTTP client with token interceptors |
| ![Tailwind](https://img.shields.io/badge/Tailwind%20CSS-06B6D4?logo=tailwindcss&logoColor=white) ![MUI](https://img.shields.io/badge/Material%20UI-007FFF?logo=mui&logoColor=white) | Styling and components |
| ![Chart.js](https://img.shields.io/badge/Recharts%20/%20Chart.js-FF6384?logo=chartdotjs&logoColor=white) | Dashboard charts |

### Payments & Tools
![Razorpay](https://img.shields.io/badge/Razorpay-0C2451?logo=razorpay&logoColor=white)
![Postman](https://img.shields.io/badge/Postman-FF6C37?logo=postman&logoColor=white)
![Git](https://img.shields.io/badge/Git-F05032?logo=git&logoColor=white)
![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)

## 🚀 Getting Started

### Prerequisites
Java 17+, Maven, Node.js 18+, MySQL 8, a Google OAuth2 client ID, and Razorpay test keys.

### Backend
```bash
cd backend
# configure src/main/resources/application.properties
#   spring.datasource.url / username / password
#   spring.security.oauth2.client.registration.google.client-id / client-secret
#   jwt.secret
#   razorpay.key-id / razorpay.key-secret
mvn spring-boot:run
```

### Frontend
```bash
cd frontend
npm install
npm run dev
```

## 📂 Project Structure
```
├── backend/     # Spring Boot (controllers, services, repositories, security)
├── frontend/    # React + Vite (pages, redux store, components)
├── library-animation.svg
└── README.md
```

## 🎥 Reference
Built while following this [YouTube playlist](https://www.youtube.com/playlist?list=PL7Oro2kvkIzIpLa5KwcGaCLQvQY1YxNe5).

## 📜 License
MIT
