package homework1.task3;

public class Book {
    private String bookName;
    private String author;
    private String genre;
    private int numberOfPages;
    private String language;
    private double price;
    public Book(){}
    public Book(String bookName, String author, String genre, int numberOfPages, String language, double price) {
        this.bookName = bookName;
        this.author = author;
        this.genre = genre;
        this.numberOfPages = numberOfPages;
        this.language = language;
        this.price = price;
    }
    public String getBookName() {
        return bookName;
    }
    public String getAuthor() {
        return author;
    }
    public String getGenre() {
        return genre;
    }
    public int getNumberOfPages() {
        return numberOfPages;
    }
    public String getLanguage() {
        return language;
    }
    public double getPrice() {
        return price;
    }
    public void setBookName(String bookName) {
        this.bookName = bookName;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }
    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }
    public void setLanguage(String language) {
        this.language = language;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    @Override
    public String toString() {
        return "Book{" + "bookName='" + bookName + ", author='" + author + ", genre='" + genre + ", numberOfPages=" + numberOfPages + ", language='" + language + ", price=" + price + '}';
    }
}
