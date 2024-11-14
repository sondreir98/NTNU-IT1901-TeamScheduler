# Running TeamScheduler Server Across a Network

## Prerequisites

1. Ensure both computers are on the same network.
2. Install Java JDK 17 or later and Apache Maven on both computers.
3. Allow port `8080` in the server computer's firewall.

---

# Steps to Start the Server

### On the Server Computer

1. Run the "ServerApplication" in cd path/to/teamscheduler/server

## Find the Server’s IP Address:

2. On Windows or Linux/Mac in bash: ipconfig
3. Note the IPv4 Address (e.g., 192.168.1.100).

## Steps to Access the Server from the Client

### On the Client Computer

### Access the Server:

4. Open a browser.
5. Enter the server's URL, Example: http://<server-ip>:8080/api/events
6. If you see JSON data or an API response, the connection is successful.
7. Start the UI application: mvn javafx:run (more detailed is explained in readme)
8. Add, remove, or update events in the UI and verify changes by refreshing the browser.
