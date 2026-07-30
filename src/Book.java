 class Book {
    static int totalBooks;
    String title;
    String author;
    String isbn;
    boolean isBorrowed;

    static{
        totalBooks = 0;
    }
     {
         totalBooks++;
     }
    Book(String title, String author, String isbn){
        this.isbn = isbn;
        this.author = author;
        this.title = title;
    }
    Book(String isbn){
        this(isbn , "unknown", "unknown");
    }
    static int getTotalBooks(){
        return totalBooks;
    }
     void borrowBook(){
        if(isBorrowed){
            System.out.println("book is already borrowed !");
        } else {
            isBorrowed = true;
            System.out.println("Enjoy "+this.title+" book");
        }
     }
     void returnBook(){
         if(isBorrowed){
             isBorrowed = false;
             System.out.println("Hope you enjoyed, please give a review ");
         }else{
             System.out.println("This book is already in library");
         }
     }

     public static void main(String[] args) {
         Book designOfThings = new Book("Design", "Author", "1");
         Book myBook = new Book("1");
         System.out.println("total books : "+getTotalBooks() );
         designOfThings.returnBook();
         designOfThings.borrowBook();
         designOfThings.borrowBook();
         myBook.borrowBook();
         myBook.returnBook();
         designOfThings.returnBook();
     }
}
