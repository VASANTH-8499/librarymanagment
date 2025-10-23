package librarymanagement;


 abstract class LibraryMember {
 protected String name;
 protected int memberId;

  public LibraryMember(String name, int memberId) {
     this.name = name;
     this.memberId = memberId;
 }

  abstract void borrowBook(Book book);

  void returnBook(Book book) {
     book.setAvailable(true);
     System.out.println(name + " returned the book: " + book.getTitle());
 }
}
