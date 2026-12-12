
class Book
{
    int bookId;
    String bookName;
    String author;
    double price;

    Book()
    {
        bookId = 0;
        bookName = "Unknown";
        author = "Unknown";
        price = 0;
    }

    Book(int bookId, String bookName, String author, double price)
    {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }

    void setBookId(int bookId)
    {
        this.bookId = bookId;
    }

    int getBookId()
    {
        return bookId;
    }

    void setBookName(String bookName)
    {
        this.bookName = bookName;
    }

    String getBookName()
    {
        return bookName;
    }

    void setAuthor(String author)
    {
        this.author = author;
    }

    String getAuthor()
    {
        return author;
    }

    void setPrice(double price)
    {
        this.price = price;
    }

    double getPrice()
    {
        return price;
    }

    void display()
    {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }

    public String toString()
    {
        return bookId + " " + bookName + " " + author + " " + price;
    }
}

class Test9
{
    public static void main(String args[])
    {
        Book b1 = new Book();
        Book b2 = new Book(101, "Java Programming", "James", 500);

        b1.setBookId(102);
        b1.setBookName("Python Programming");
        b1.setAuthor("Guido");
        b1.setPrice(600);

        b1.display();
        System.out.println(b2);

        System.out.println("Hashcode: " + b1.hashCode());
        System.out.println("Hashcode: " + b2.hashCode());
    }
}
