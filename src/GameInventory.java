import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GameInventory {
    private final ArrayList<Game> games = new ArrayList<>();

    public void addGame(String gameTitle, String gameGenre, Console gameConsole, int gameReleaseYear) {

        Game game = new Game(gameTitle, gameGenre, gameConsole, gameReleaseYear);

        saveGame(game);
    }

    public List<Game> getAllGames() {
        return List.copyOf(games);
    }

    public Game searchForGame(String gameTitle) {
        for (Game game : games) {
            if (game.getTitle().equalsIgnoreCase(gameTitle)){
                return game;
            }
        }
        return null;
    }

    public boolean removeGame(String gameTitle) {
        return games.removeIf(game -> game.getTitle().equalsIgnoreCase(gameTitle));

    }

    private void saveGame(Game game) {
        games.add(game);
    }
}
