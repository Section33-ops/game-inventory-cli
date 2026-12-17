import java.util.Map;

public interface GameRepository {

    void addGame(String gameTitle, Genre gameGenre, Console gameConsole, int gameReleaseYear);
    Map<Integer, Game> getAllGames();
    Game searchForGame(String gameTitle);
    boolean removeGame(String gameTitle);

}
