package zad4;

public record Book(String title, String author, String yearOfPublication) {
    public String describbe(){
        return "ccc" + title + " i " + author;
    }
}
