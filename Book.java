public class Book {
    private String title;
    private int year;
    private String genre;
    private Author author;

    public Book(String title, int year, String genre, Author author) {
        this.title = title;
        this.year = year;
        this.genre = genre;
        this.author = author;
    }

    public String getTitle() { return title; }

    public void printInfo() {
        System.out.println("  Title: " + title);
        System.out.println("  Year: " + year);
        System.out.println("  Genre: " + genre);
        author.printInfo();
    }
}
