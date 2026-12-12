public class Game {

    String title;
    String genre;
    String console;
    int releaseYear;

    Game(String title, String genre, String console, int releaseYear){
        this.title = title;
        this.genre = genre;
        this.console = console;
        this.releaseYear = releaseYear;
    }

    Game(String title){
        this.title = title;
    }

    @Override
    public String toString(){
        return "Game title: " + this.title + "\nGame genre: " + this.genre + "\nGame console: " + this.console + "\nGame release year: " + this.releaseYear;
    }
}
