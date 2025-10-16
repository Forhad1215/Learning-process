package BasicStructureOfOOP;

public class MultipleObject {
    public static void main(String[] args) {
        Book b1 = new Book();
        Book b2 = new Book();
        Book b3 = new Book();

        b1.bookName = "Dune";
        b1.authorName = "Someone";
        b1.bookType = "Mystery";
        
        b2.bookName = "Harry Potter";
        b2.authorName = "J.K Rowling";
        b2.bookType = "Magical mystry";
        
        b3.bookName = "Chronology of Narniya";
        b3.authorName = "C.S. Lewis";
        b3.bookType = "Mystery and fantasy";
        
        b1.bookDetails();
        b2.bookDetails();
        b3.bookDetails();
        
    }

}
