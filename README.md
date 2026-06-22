# Library-Management-System

A simple, console-based Java application that allows users to manage basic library operations. This project demonstrates core Object-Oriented Programming (OOP) concepts, data handling using `ArrayList`, and user input validation.

##  Features

The system operates via an interactive command-line menu with the following features:

* **Add Book:** Enter a unique Book ID, Title, and Author to add a new book to the library. Includes duplicate ID prevention.
* **Display All Books:** View a formatted list of all books currently in the library, including their availability status.
* **Search Book:** Quickly find a specific book's details by entering its unique ID.
* **Delete Book:** Remove a book from the library database using its ID.
* **Update Title:** Modify the title of an existing book.
* **Issue Book:** Check out a book. The system verifies if the book exists and is currently available before updating its status.
* **Return Book:** Check a book back into the library, updating its status to available.
* **Input Validation:** Prevents program crashes by handling invalid user inputs (e.g., typing letters instead of numbers).

## Technologies Used

* **Language:** Java (JDK 8 or higher recommended)
* **Data Structures:** `ArrayList` for dynamic memory storage
* **Libraries:** `java.util.Scanner`, `java.util.InputMismatchException`
