# ⚡ ClipSync | Real-time Cross-Device Hub

**ClipSync** is a high-performance, local cloud synchronization platform. It bridges the gap between your devices (Laptop & Mobile) by creating a secure, real-time tunnel for text, code, and heavy files over your local network—without internet dependency.

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.4-green?style=for-the-badge&logo=spring)
![WebSocket](https://img.shields.io/badge/WebSocket-STOMP-blue?style=for-the-badge)
![Tailwind CSS](https://img.shields.io/badge/Tailwind_CSS-3.0-cyan?style=for-the-badge&logo=tailwindcss)

## 🚀 Core Modules

### 1. 💬 Real-time Chat Workspace
* **Instant Sync:** Zero-latency messaging using **Spring WebSockets**.
* **Multimedia:** Supports Image and Video sharing via multipart uploads.
* **Identity:** Visual "P1/P2" identity system to distinguish users.
* **Security:** Create private, password-protected chat rooms.

### 2. 💻 Code Studio
* **Syntax Highlighting:** Auto-detects languages (Java, Python, HTML, etc.) using `highlight.js`.
* **Formatting Preservation:** Keeps tabs, spaces, and indentation perfect.
* **Notes:** Attach context/notes to every code snippet.
* **Strict Mode:** Automatically filters out non-code content (images/files) to keep the workspace clean.

### 3. 📂 File Drop Zone
* **Heavy Transfer:** Drag-and-drop support for large files (GBs) over LAN.
* **Visual Cards:** Auto-detects file types (PDF, ZIP, MP4) and displays appropriate icons.
* **Session Isolation:** Files are scoped to specific rooms, preventing data leaks.

---

## 🛠️ Technical Architecture

* **Backend:** Java 21, Spring Boot 3.4.0
* **Real-time Protocol:** WebSocket over STOMP
* **Database:** H2 In-Memory Database (with Spring Data JPA)
* **Frontend:** HTML5, Vanilla JS (ES6+), Tailwind CSS (CDN)
* **Network Logic:** Custom Java controller to auto-detect IPv4 address for QR generation.

## 📦 How to Run

1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/YOUR-USERNAME/nexus-sync.git](https://github.com/YOUR-USERNAME/nexus-sync.git)
    ```
2.  **Open in IDE:** Import as a **Maven Project** in Eclipse or IntelliJ.
3.  **Run:** Execute `BackendApplication.java`.
4.  **Access:**
    * Open browser: `http://localhost:8080`
    * **Connect Mobile:** Click **"Connect Device"** on the dashboard to generate a QR code for your local IP.

## 🔒 Security Features
* **Session Isolation:** Every "Hub" (Chat/Code/File) runs on a unique Session ID.
* **Lock Protocol:** Rooms can be locked with a password. The backend validates the password before serving history via REST API.
* **Network-Only:** Data never leaves your local WiFi network.

---
*Developed by [Ronit Bhat]*