Deep Packet Analyzer

A network traffic monitoring backend application built using Java and Spring Boot that captures and analyzes network packets in real time. The system extracts packet metadata such as source IP, destination IP, protocol, and port numbers and exposes REST APIs to inspect network traffic.

This project demonstrates network programming, packet analysis, and backend API development using Java.

Features

Live network packet capture

Packet metadata extraction (IP, ports, protocol)

Suspicious traffic detection rules

REST APIs to inspect captured packets

Embedded database storage

Built using Spring Boot architecture

Architecture
Network Interface
        ↓
Packet Capture (Pcap4J)
        ↓
Packet Parsing
        ↓
Traffic Analysis
        ↓
Local Database
        ↓
Spring Boot REST API

The application listens to a network interface and processes incoming packets using Pcap4J, then stores packet metadata and exposes APIs for analysis.

Technologies Used

Java

Spring Boot

Maven

Pcap4J

H2 Embedded Database

REST APIs

Project Structure
deep-packet-analyzer
│
├── src/main/java/com/network/dpi
│   ├── controller
│   │       PacketController.java
│   │
│   ├── service
│   │       PacketCaptureService.java
│   │
│   ├── repository
│   │       PacketRepository.java
│   │
│   ├── model
│   │       PacketLog.java
│   │
│   └── DeepPacketAnalyzerApplication.java
│
├── pom.xml
├── README.md
└── .gitignore
API Endpoints
Start Packet Capture
POST /packets/start

Example:

http://localhost:8080/packets/start?interfaceName=\Device\NPF_{INTERFACE_ID}
Get All Captured Packets
GET /packets

Returns all stored packet logs.

Get Suspicious Packets
GET /packets/suspicious

Returns packets flagged as suspicious based on detection rules.

Running the Project
1. Clone the repository
git clone https://github.com/Suraj0242/deep-packet-analyzer.git
2. Install dependencies

Requirements:

Java 17+

Maven

Npcap driver installed

Download Npcap:

https://npcap.com/

3. Run the application
mvn spring-boot:run

The server will start at:

http://localhost:8080
Generating Network Traffic

After starting packet capture, generate network traffic to analyze packets.

Example:

ping google.com

or browse websites in your browser.

Database

The project uses an embedded H2 database.

Access the console:

http://localhost:8080/h2-console

JDBC URL:

jdbc:h2:file:./packetdb
Future Improvements

Possible improvements include:

Protocol detection (HTTP, DNS, TLS)

Real-time traffic analytics

Network anomaly detection

Visualization dashboard

Distributed packet analysis

Learning Outcomes

This project demonstrates:

Network packet capture using Java

Backend API development with Spring Boot

Deep packet inspection fundamentals

Integration of native networking libraries with Java
