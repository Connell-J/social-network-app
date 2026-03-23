# Social Network App

A Java social media-style application that manages users and friendships using a custom linked list. The app reads a text file of commands to dynamically build and modify a social network at runtime.

## How It Works

The app parses a text file where each line contains a command and name(s). Commands control the entire network:

| Command | Description |
|--------|-------------|
| `P` | Add a new user with a security level (0 = private, 1 = public) |
| `F` | Make two users friends |
| `U` | Unfriend two users |
| `L` | List all friends of a user |
| `Q` | Check if two users are friends |
| `V` | List friends and friends-of-friends based on security level |

Each user's friend list is implemented as a custom linked list, and the `V` command filters visibility based on whether users are strangers or mutuals.

## Project Structure
├── User.java                  # Represents a user and their security level
├── FriendList.java            # Custom linked list of friends
├── Node.java                  # Node class for the linked list
├── SFacebook.java             # Core app logic and command processing
├── FriendNotFoundException.java  # Custom exception for missing users
└── Project5.java              # Entry point, reads the text file and runs the app

## How to Run

1. Clone the repository
2. Open the project in **Eclipse**
3. Add your commands text file to the project directory
4. Run `Project5.java`

## Concepts Demonstrated

- Custom linked list implementation
- File I/O and command parsing
- Custom exceptions
- Tiered visibility and access control logic
- Object-oriented design
