package zad2;

public class Ebook extends Book {
    private int typPliku;

    public Ebook(String title, String author, int typPliku){
        super(title,author);
        this.typPliku = typPliku;
    }
    public void uzycie(){
        this.author = "Adam Mickiewicz"; // To działało i działa nadal bezpośrednio

        this.setTitle("costam");         // SUKCES: Teraz zmieniasz tytuł za pomocą publicznej metody!
    }

}
