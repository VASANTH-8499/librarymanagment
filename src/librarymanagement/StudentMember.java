package librarymanagement;

 class StudentMember extends LibraryMember {

 public StudentMember(String name, int memberId) {
     super(name, memberId); 
 }

  @Override
 void borrowBook(Book book) {
     if (book.isAvailable()) {
         book.setAvailable(false);
         System.out.println(name + " (Student) borrowed the book: " + book.getTitle());
     } else {
         System.out.println("Sorry, " + book.getTitle() + " is already borrowed.");
     }
 }
}
