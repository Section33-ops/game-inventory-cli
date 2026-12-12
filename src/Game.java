public class Game {

    private final String title;
    private String genre;
    private String console;
    private int releaseYear;

    Game(String title, String genre, String console, int releaseYear){
        this.title = title;
        this.genre = genre;
        this.console = console;
        this.releaseYear = releaseYear;
    }

    Game(String title){
        this.title = title;
    }

    public String getTitle() {
        return this.title;
    }

    public String getGenre() {
        return this.genre;
    }

    public String getConsole() {
        return this.console;
    }

    public int getReleaseYear() {
        return this.releaseYear;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setConsole(String console) {
        this.console = console;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    @Override
    public String toString(){
        return "Game title: " + this.title + "\nGame genre: " + this.genre + "\nGame console: " + this.console + "\nGame release year: " + this.releaseYear;
    }
}
