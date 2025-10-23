package librarymanagement;


public class Main {
 public static void main(String[] args) {

      Library library = new Library();

      Book b1 = new Book("Java Basics", "James Gosling");
     Book b2 = new Book("OOP Concepts", "Bjarne Stroustrup");
     library.addBook(b1);
     library.addBook(b2);

      LibraryMember student = new StudentMember("Vasanth", 101);
     LibraryMember teacher = new TeacherMember("Ganesh", 201);

      library.showAvailableBooks();

      student.borrowBook(b1);
     teacher.borrowBook(b1);
     teacher.borrowBook(b2);

      library.showAvailableBooks();

      student.returnBook(b1);
     library.showAvailableBooks();
 }
}
