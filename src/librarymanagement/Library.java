package librarymanagement;

import java.util.*;

class Library {
 private List<Book> books; 

 public Library() {
     books = new ArrayList<>();
 }

  public void addBook(Book book) {
     books.add(book);
     System.out.println(book.getTitle() + " by " + book.getAuthor() + " added to library.");
 }

  public void showAvailableBooks() {
     System.out.println("\nAvailable Books:");
     for (Book b : books) {
         if (b.isAvailable()) {
             System.out.println("- " + b.getTitle() + " by " + b.getAuthor());
         }
     }
 }
}
