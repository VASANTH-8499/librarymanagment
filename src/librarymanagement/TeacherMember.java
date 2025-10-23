package librarymanagement;


class TeacherMember extends LibraryMember {

 public TeacherMember(String name, int memberId) {
     super(name, memberId);
 }

 @Override
 void borrowBook(Book book) {
      if (book.isAvailable()) {
         book.setAvailable(false);
         System.out.println(name + " (Teacher) borrowed the book: " + book.getTitle());
     } else {
         System.out.println("Book not available right now, but " + name + " (Teacher) is added to priority list.");
     }
 }
}
