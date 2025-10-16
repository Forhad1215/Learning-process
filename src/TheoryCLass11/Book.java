package TheoryCLass11;

import java.util.Scanner;


public class Book {
    String title;
    String author;
    int totalCopies;
    int issuedCopies;

    Book(String title, String author, int totalCopies) {
        this.title = title;
        this.author = author;
        this.totalCopies = totalCopies;
        this.issuedCopies = 0;
    }

    // Issue a book if available
    void issueBook() {
        if (issuedCopies < totalCopies) {
            issuedCopies++;
            System.out.println(title + " issued successfully.");
        } else {
            System.out.println("No copies of " + title + " are available to issue.");
        }
    }

    // Return a book
    void returnBook() {
        if (issuedCopies > 0) {
            issuedCopies--;
            System.out.println(title + " returned successfully.");
        } else {
            System.out.println("No copies of " + title + " are currently issued.");
        }
    }

    // Display book info
    void showInfo() {
        System.out.println("Title: " + title + ", Author: " + author);
        System.out.println("Available Copies: " + (totalCopies - issuedCopies));
    }
}
