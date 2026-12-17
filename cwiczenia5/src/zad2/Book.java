package zad2;

public class Book {
    private String title;
    protected String author;

    public Book(String title, String author){
        this.title = title;
        this.author = author;
    }

    // Dodajemy setter dla pola title, aby klasy potomne (i inne) mogły go zmieniać
    public void setTitle(String title) {
        this.title = title;
    }

    // Twoje dotychczasowe gettery
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
}
