# 💬 Java Multi-Client Chat Application

A real-time multi-client chat application developed in **Java** using **Socket Programming**, **Multithreading**, and **Java Swing GUI**. The application allows multiple users to communicate over a local network with real-time message broadcasting.

---

## 📌 Features

- ✅ Multi-client communication
- ✅ Real-time message broadcasting
- ✅ Username support
- ✅ Join/Leave notifications
- ✅ Java Swing GUI
- ✅ Multithreading
- ✅ Socket Programming (TCP)
- ✅ Chat logging
- ✅ Clean and modular project structure

---

## 🛠️ Tech Stack

- **Language:** Java
- **GUI:** Java Swing
- **Networking:** Java Socket Programming (TCP)
- **Concurrency:** Multithreading
- **IDE:** Visual Studio Code / IntelliJ IDEA / Eclipse
- **JDK:** Java 17+ (or compatible)

---

## 📂 Project Structure

```
Chat-App-Socket-Programming/
│
├── bin/
│
├── logs/
│   └── chatlog.txt
│
├── screenshots/
│
├── src/
│   ├── client/
│   │   └── ChatClient.java
│   │
│   ├── server/
│   │   ├── ChatServer.java
│   │   └── ClientHandler.java
│   │
│   ├── gui/
│   │   └── ChatClientGUI.java
│   │
│   └── common/
│       └── ChatLogger.java
│
├── README.md
└── .gitignore
```

---

## 🚀 How to Run

### Step 1: Compile the Project

```bash
javac -d bin src/server/*.java src/client/*.java src/gui/*.java src/common/*.java
```

### Step 2: Start the Server

```bash
java -cp bin server.ChatServer
```

### Step 3: Open Client GUI

Run the following command in two separate terminals:

```bash
java -cp bin gui.ChatClientGUI
```

### Step 4: Enter Username

Example:

```
Srijita
```

```
Swastika
```

Now both users can exchange messages in real time.

---

## 📷 Screenshots

Add your project screenshots inside the `screenshots` folder.

Example:

```
screenshots/
├── server.png
├── client1.png
├── client2.png
└── gui.png
```

---

## ⚙️ How It Works

1. The server starts and listens on port **5000**.
2. Each client connects to the server using TCP sockets.
3. Every client is handled by a separate thread.
4. Messages received by the server are broadcast to all connected clients.
5. Join and leave events are displayed to all users.
6. Chat messages are stored in a log file.

---

## 📚 Concepts Used

- Java Socket Programming
- TCP Communication
- Client-Server Architecture
- Multithreading
- Java Swing
- Event Handling
- File Handling
- Object-Oriented Programming

---

## 🎯 Future Enhancements

- Private Messaging
- Emoji Support
- File Sharing
- Image Sharing
- Online User List
- Message Encryption
- User Authentication
- Database Integration

---

## 👩‍💻 Author

**Srijita Mukherjee**

B.Tech – Computer Science & Engineering

---

## 📜 License

This project is developed for educational purposes and learning Java Socket Programming.