import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

class Book {
    int id;
    String title;
    String author;
    boolean isAvailable;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    void display() {
        System.out.println("ID     : " + id);
        System.out.println("Title  : " + title);
        System.out.println("Author : " + author);
        System.out.println("Status : " + (isAvailable ? "Available" : "Issued"));
        System.out.println("-------------------");
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<>();

        while (true) {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book by ID");
            System.out.println("4. Delete Book");
            System.out.println("5. Update Book Title");
            System.out.println("6. Issue Book");
            System.out.println("7. Return Book");
            System.out.println("8. Exit");
            System.out.print("Enter Choice: ");

            int choice;
            try {
                choice = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
                continue;
            }

            switch (choice) {

                case 1: // Add Book
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    boolean duplicate = false;
                    for (Book b : books) {
                        if (b.id == id) {
                            System.out.println("Book with ID " + id + " already exists!");
                            duplicate = true;
                            break;
                        }
                    }
                    if (duplicate) break;

                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    books.add(new Book(id, title, author));
                    System.out.println("Book Added Successfully!");
                    break;

                case 2: // Display All Books
                    if (books.isEmpty()) {
                        System.out.println("No Books Found!");
                    } else {
                        for (Book b : books) {
                            b.display();
                        }
                    }
                    break;

                case 3: // Search Book by ID
                    System.out.print("Enter Book ID to Search: ");
                    int searchId = sc.nextInt();
                    sc.nextLine();

                    boolean found = false;
                    for (Book b : books) {
                        if (b.id == searchId) {
                            b.display();
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Book Not Found!");
                    }
                    break;

                case 4: // Delete Book
                    System.out.print("Enter Book ID to Delete: ");
                    int deleteId = sc.nextInt();
                    sc.nextLine();

                    boolean deleted = false;
                    for (int i = 0; i < books.size(); i++) {
                        if (books.get(i).id == deleteId) {
                            books.remove(i);
                            deleted = true;
                            System.out.println("Book Deleted Successfully!");
                            break;
                        }
                    }
                    if (!deleted) {
                        System.out.println("Book Not Found!");
                    }
                    break;

                case 5: // Update Book Title
                    System.out.print("Enter Book ID to Update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    boolean updated = false;
                    for (Book b : books) {
                        if (b.id == updateId) {
                            System.out.print("Enter New Title: ");
                            b.title = sc.nextLine();
                            System.out.println("Title Updated Successfully!");
                            updated = true;
                            break;
                        }
                    }
                    if (!updated) {
                        System.out.println("Book Not Found!");
                    }
                    break;

                case 6: // Issue Book
                    System.out.print("Enter Book ID to Issue: ");
                    int issueId = sc.nextInt();
                    sc.nextLine();

                    boolean issueFound = false;
                    for (Book b : books) {
                        if (b.id == issueId) {
                            issueFound = true;
                            if (b.isAvailable) {
                                b.isAvailable = false;
                                System.out.println("Book Issued Successfully!");
                            } else {
                                System.out.println("Book is already issued!");
                            }
                            break;
                        }
                    }
                    if (!issueFound) {
                        System.out.println("Book Not Found!");
                    }
                    break;

                case 7: // Return Book
                    System.out.print("Enter Book ID to Return: ");
                    int returnId = sc.nextInt();
                    sc.nextLine();

                    boolean returnFound = false;
                    for (Book b : books) {
                        if (b.id == returnId) {
                            returnFound = true;
                            if (!b.isAvailable) {
                                b.isAvailable = true;
                                System.out.println("Book Returned Successfully!");
                            } else {
                                System.out.println("Book was not issued!");
                            }
                            break;
                        }
                    }
                    if (!returnFound) {
                        System.out.println("Book Not Found!");
                    }
                    break;

                case 8:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}