class Book{
    String title;
    String author;
    int year;

    Book (String t , String a , int y){
        title = t;
        author = a;
        year = y;
    }
    void display(){
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);    
        System.out.println("Year: " + year);
    }
    boolean isSame(Book b){
        return this.title.equals(b.title)&&
                this.author.equals(b.author)&&
                this.year == b.year;
    }
}
public class question26{
    public static void main(String[] args) {
        Book book1 = new Book("1984", "George Orwell", 1949);
        Book book2 = new Book("1984", "George Orwell", 1949);
        Book book3 = new Book("Brave New World", "Aldous Huxley", 1932);

        book1.display();
        book2.display();
        book3.display();
        
        if(book1.isSame(book3)){
            System.out.println("book1 and book3 are the same.");
        } else if(book1.isSame(book2)){
            System.out.println("book1 and book2 are the same.");
        } else if(book2.isSame(book3)){
            System.out.println("book2 and book3 are the same.");
        } else {
            System.out.println("No books are the same.");
        }        
    }
}
