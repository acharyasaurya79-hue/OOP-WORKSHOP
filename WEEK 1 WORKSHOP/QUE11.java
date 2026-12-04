
class Book {
    String title;
    String author;
    int year;

   
    Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    
  
    public String toString() {
        return "Book Title: " + title +
               "\nAuthor: " + author +
               "\nYear: " + year;
    }
}

public class Main {
    public static void main(String[] args) {

        Book b1 = new Book("Java Programming", "James Gosling", 1995);

        System.out.println(b1);
    }
}
