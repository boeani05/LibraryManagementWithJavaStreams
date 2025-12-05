# 📚 Java Library Management System (CLI)

This is a console-based application built with Java, demonstrating core concepts of modern Java development, particularly focusing on the **Java Stream API** for efficient data processing. It simulates a basic library management system, allowing users to perform various operations on a collection of books.

## ✨ Features

The application provides the following functionalities through an interactive command-line menu:

1.  **List all Books:** Display all books currently in the library with detailed information.
2.  **Find book by Author:** Search for the first book by a specified author.
3.  **Sort books by Release Year:** List all books sorted by their publication year.
4.  **List all Titles:** Display only the titles of all books.
5.  **List books per Genre:** Count and display the number of books for each genre.
6.  **Find oldest Book:** Identify and display the oldest book in the library.
7.  **Check, if Book exists:** Verify if a book with a specific title is present.
8.  **Sort books by Year:** List books published from a specific year onwards, sorted by year.
9.  **Return Top Three books of Genre:** Display the first three books for a given genre.
10. **Exit:** Terminate the application.

## 🚀 Technologies Used

*   **Java 17+:** Leverages modern Java features like `records` and the `.toList()` Stream collector.
*   **Java Stream API:** Extensively used for declarative, functional-style operations on collections (e.g., `filter`, `map`, `sorted`, `min`, `limit`, `collect(groupingBy/counting)`).
*   **`Optional` API:** Used for robust handling of potentially absent values, preventing `NullPointerExceptions` with methods like `ifPresentOrElse`.
*   **`Scanner`:** For handling user input in the command-line interface.
*   **Exception Handling:** Implemented to gracefully manage invalid user inputs.

## 🎯 Skills Demonstrated

This project showcases practical experience in:

*   **Object-Oriented Programming (OOP) in Java:** Designing and implementing classes (`Book`, `LibraryManagement`, `Library`).
*   **Functional Programming with Java Streams:** Efficient and readable data manipulation using the Stream API.
*   **Modern Java Features:** Utilizing `records` for concise data classes and `Optional` for null-safe programming.
*   **Basic Command-Line Interface (CLI) Development:** Building an interactive user experience.
*   **Input Validation & Error Handling:** Creating robust applications that can handle unexpected user input.
*   **Git & GitHub:** Version control and project sharing.

## 🛠️ How to Run

1.  **Clone the repository:**
    ```bash
    git clone https://github.com/boeani05/LibraryManagementWithJavaStreams.git
    cd LibraryManagementWithJavaStreams/src
    ```
2.  **Compile the Java files:**
    Ensure you have Java 17 (or newer) installed.
    ```bash
    javac Book.java LibraryManagement.java Library.java
    ```
3.  **Run the application:**
    ```bash
    java Library
    ```

## 💡 Usage

Once the application starts, you will be presented with a menu. Enter the corresponding number to select an option and follow the prompts.
1. **List all Books**
2. **Find book by Author**
3. **Sort books by Release Year**
4. **List all Titles**
5. **List books/genre**
6. **List oldest Book**
7. **Check, if Book exists**
8. **Sort books by Year**
9. **Return Top Three books of Genre**
10. **Exit**