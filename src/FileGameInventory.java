import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class FileGameInventory implements GameRepository {

    private final HashMap<Integer, Game> games = new HashMap<>();

    public FileGameInventory() {
        getGamesFromFile();
    }

    public void addGame(String gameTitle, Genre gameGenre, Console gameConsole, int gameReleaseYear) {

        Game game = new Game(gameTitle, gameGenre, gameConsole, gameReleaseYear);

        saveGame(game);
    }

    public Map<Integer, Game> getAllGames() {
        return Map.copyOf(games);
    }

    public Game searchForGame(String gameTitle) {

        for (Game game : games.values()) {
            if (game.getTitle().equalsIgnoreCase(gameTitle)) {
                return game;
            }
        }

        return null;
    }

    public boolean removeGame(String gameTitle) {
        int idToRemove = -1;
        for (Map.Entry<Integer, Game> gameEntry : games.entrySet()) {
            if (gameEntry.getValue().getTitle().equalsIgnoreCase(gameTitle)) {
                idToRemove = gameEntry.getValue().getGameId();
                break;
            }
        }

        if (idToRemove != -1) {
            games.remove(idToRemove);
            saveGameArrayToFile();
            return true;
        } else {
            return false;
        }
    }

    private void saveGame(Game game) {
        games.put(game.getGameId(), game);
        saveGameToFile(game);
    }

    private void saveGameArrayToFile() {
        String filePath = "games.csv";

        try (FileWriter writer = new FileWriter(filePath)) {
            String content;
            for (Game g : games.values()) {
                int gameId = g.getGameId();
                String gameTitle = g.getTitle();
                Genre gameGenre = g.getGenre();
                Console gameConsole = g.getConsole();
                int gameReleaseYear = g.getReleaseYear();
                content = String.join(",", String.valueOf(gameId), gameTitle, String.valueOf(gameGenre), String.valueOf(gameConsole), String.valueOf(gameReleaseYear)) + System.lineSeparator();

                writer.write(content);
//                System.out.println(content + " Saved to file");
            }
        } catch (FileNotFoundException e) {
            System.out.println("File path not found");
        } catch (IOException e) {
            System.out.println("Could not write to file");
        }
    }

    private void saveGameToFile(Game game) {
        String filePath = "games.csv";

        try (FileWriter writer = new FileWriter(filePath, true)) {
            String content;
            int gameId = game.getGameId();
            String gameTitle = game.getTitle();
            Genre gameGenre = game.getGenre();
            Console gameConsole = game.getConsole();
            int gameReleaseYear = game.getReleaseYear();
            content = String.join(",", String.valueOf(gameId), gameTitle, String.valueOf(gameGenre), String.valueOf(gameConsole), String.valueOf(gameReleaseYear)) + System.lineSeparator();

            writer.write(content);
//            System.out.println("Saved to file");
        } catch (
                FileNotFoundException e) {
            System.out.println("File path not found");
        } catch (IOException e) {
            System.out.println("Could not write to file");
        }
    }

    private void getGamesFromFile() {
        String filePath = "games.csv";

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] columns = line.split(",");
//                System.out.println("Game id: " + columns[0]);
//                System.out.println("Game title: " + columns[1]);
//                System.out.println("Game genre: " + columns[2]);
//                System.out.println("Game console: " + columns[3]);
//                System.out.println("Game release year: " + columns[4]);
//                System.out.println(" ");

                String gameTitle = columns[1].trim();
                Genre gameGenre = Genre.valueOf(columns[2].trim());
                Console gameConsole = Console.valueOf(columns[3].trim());
                int gameReleaseYear = Integer.parseInt(columns[4].trim());

                Game game = new Game(gameTitle, gameGenre, gameConsole, gameReleaseYear);

                games.put(game.getGameId(), game);
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        } catch (IOException e) {
            System.out.println("Something went wrong");
        }
    }

}
