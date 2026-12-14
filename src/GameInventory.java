import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GameInventory {
//    private final ArrayList<Game> games = new ArrayList<>();
    private final HashMap<Integer, Game> games = new HashMap<>();

    public void addGame(String gameTitle, Genre gameGenre, Console gameConsole, int gameReleaseYear) {

        Game game = new Game(gameTitle, gameGenre, gameConsole, gameReleaseYear);

        saveGame(game);
    }

    public Map<Integer, Game> getAllGames() {
        return Map.copyOf(games);
    }

    public Game searchForGame(String gameTitle) {

        for (Game game : games.values()) {
            if(game.getTitle().equalsIgnoreCase(gameTitle)){
                return game;
            }
        }

        return null;
    }

    public boolean removeGame(String gameTitle) {
        int idToRemove = -1;
        for (Map.Entry<Integer, Game> gameEntry : games.entrySet()) {
            if(gameEntry.getValue().getTitle().equalsIgnoreCase(gameTitle)){
                idToRemove = gameEntry.getValue().getGameId();
                break;
            }
        }

        if (idToRemove != -1) {
            games.remove(idToRemove);
            return true;
        } else {
            return false;
        }
    }

    private void saveGame(Game game) {
        games.put(game.getGameId(), game);
    }
}
