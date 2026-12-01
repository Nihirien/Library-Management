# Library Management

A Java library-management project currently being built as a learning exercise.

## Overview

The project models books, library members, and a librarian. The `Library` class owns the book and member lists, while the librarian delegates management operations to the library.

## Implemented so far

- Automatic in-memory IDs for users and books.
- Sample books and members loaded when a `Library` is created.
- Add and remove operations for books and members.
- Librarian methods that delegate member and book operations to `Library`.
- Basic member borrowing and returning methods are started.

## Current status

This project is still in progress and is not ready to run: the call in `Main.main` is unfinished. Member borrowing also needs its borrowed-book list initialized before it can be used.

## Next steps

- Finish the member-add call in `Main.main` and capture the returned ID.
- Compile and run the project, fixing any errors.
- Initialize and test a member's borrowed-book list.
- Test adding and removing books and members.

## Project structure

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
