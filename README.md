# Library Management System

A console-based Java library management project, built as a learning project and actively being improved.

## Features

- Librarian and member sign-in with automatically assigned IDs.
- Librarian options to restock books, add or remove members, add or remove books, and change a password.
- Member options to borrow or return books, view borrowed books, change a password, and log out.
- Sample books and accounts are loaded when the application starts.

## Requirements

- Java Development Kit (JDK) with `java` and `javac` available in your terminal.

Check your installation:

```powershell
java -version
javac -version
```

## Compile and run

Open PowerShell in the project root (the folder containing `src` and this README), then compile all Java source files:

```powershell
$javaFiles = Get-ChildItem .\src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
New-Item -ItemType Directory -Force .\out | Out-Null
javac -d .\out $javaFiles
```

If compilation succeeds, start the application:

```powershell
java -cp .\out Main
```

The `out` directory contains generated class files and is excluded from Git.

## Project layout

```text
src/
  Main.java
  model/
    Book.java
    Librarian.java
    Library.java
    Member.java
    User.java
```

## Development status

This is a work in progress. The goal is to keep improving the project during December 2026 and aim to finish it by **December 31, 2026**.

Library data is currently held in memory and resets when the application closes. Planned improvements include testing each menu flow, fixing remaining menu-flow issues, improving input handling, and saving library data so it can persist between runs.

Sample account details are currently hard-coded for local practice. Use only dummy passwords; do not put real credentials in the source code.
