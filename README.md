# Network Lab 1 - Single Client Socket Server

This Java project demonstrates a basic TCP client/server socket application. The server listens on port `3248`, receives a text command from the client, processes it, and sends the result back.

## Features

- `Atext` sorts `text` in ascending character order.
- `Ctext` sorts `text` and then reverses it.
- `Dtext` converts `text` to uppercase.
- Any other input is returned unchanged.
- `exit` closes the connection.

## Code Review Fixes

- Sorting now applies only to the message payload after the command character.
- Added safe handling for empty messages and closed server responses.
- Used `try-with-resources` to close sockets and streams correctly.
- Added constants for host and port.

## Run

Compile:

```bash
javac -d out src/netlab1/*.java
```

Run the server first:

```bash
java -cp out netlab1.Server
```

Run the client in another terminal:

```bash
java -cp out netlab1.Client
```

## Screenshots

Screenshots are included in `docs/screenshots/`.
