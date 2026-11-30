# Java Communication Socket Platform
This is a Java-based communication platform that utilizes WebSockets for real-time communication between 
clients (i.e., people) and a server (i.e., an intermediary). The platform is designed to act as a chat applications accessible via the terminal.

## Getting Started
To get started with the Java Communication Socket Platform, follow these steps:

1. Clone the repository to your local machine.
2. Navigate to the project directory.
3. Build the project using Gradle or your preferred build tool.
4. Run the server by executing the `Main` class in the `server` module.
5. Run the client by executing the `Main` class in the `client` module.
6. Connect to the server using the client and start sending messages.
7. Enjoy real-time communication with other clients connected to the server!

### Project Structure
The project is organized into two main "subprojects": `server` and `client`. The `server` module contains 
the code for the WebSocket server, while the `client` module contains the code for the user interaction and
message sending.

### Dependencies
The project uses the following dependencies:
- [Java-WebSocket](https://github.com/TooTallNate/Java-WebSocket): A Java implementation of the WebSocket protocol.
- [SLF4J](http://www.slf4j.org/): An abstracted logging library to enhance logging capabilities.