public class Game {

    private final String title;
    private Genre genre;
    private Console console;
    private int releaseYear;
    private static int id;
    private int gameId;

    Game(String title, Genre genre, Console console, int releaseYear){
        id++;
        gameId = id;
        this.title = title;
        this.genre = genre;
        this.console = console;
        this.releaseYear = releaseYear;
    }

    Game(String title){
        this.title = title;
    }

    public int getGameId() {
        return gameId;
    }

    public String getTitle() {
        return this.title;
    }

    public Genre getGenre() {
        return this.genre;
    }

    public Console getConsole() {
        return this.console;
    }

    public int getReleaseYear() {
        return this.releaseYear;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public void setConsole(Console console) {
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
