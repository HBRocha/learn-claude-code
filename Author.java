public class Author {
    private String name;
    private int birthYear;
    private String nationality;

    public Author(String name, int birthYear, String nationality) {
        this.name = name;
        this.birthYear = birthYear;
        this.nationality = nationality;
    }

    public String getName() { return name; }

    public void printInfo() {
        System.out.println("  Author: " + name);
        System.out.println("  Birth Year: " + birthYear);
        System.out.println("  Nationality: " + nationality);
    }
}
