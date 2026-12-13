import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        GameInventory gameInventory = new GameInventory();

        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\nGame Inventory CLI");
            System.out.println("Choose an option(1 - 5):");
            System.out.println("1. List all games \n2. Add Game \n3. Remove Game \n4. Search for Game \n5. Exit");
            int usrOption = Integer.parseInt(scanner.nextLine());

            switch (usrOption){
                case 1 -> listGames(gameInventory);
                case 2 -> addGame(scanner, gameInventory);
                case 3 -> removeGame(scanner, gameInventory);
                case 4 -> searchForGame(scanner, gameInventory);
                case 5 -> isRunning = false;
                default -> System.out.println("Invalid option. Please choose 1 - 4.");
            }
        }
    }

    public static void addGame(Scanner scanner, GameInventory gameInventory) {
        System.out.println("Add Game");

        System.out.println("Enter game title: ");
        String gameTitle = scanner.nextLine();

        System.out.println("1. ACTION | 2. RPG |  3. SHOOTER | 4. SPORTS | 5. OTHER");
        System.out.println("Enter game genre(1 - 5): ");
        int gameGenreId = Integer.parseInt(scanner.nextLine());

        System.out.println("1. PC | 2. PS5 | 3. XBOX | 4. SWITCH | 5. OTHER");
        System.out.println("Enter game console(1 - 5): ");
        int gameConsoleId = Integer.parseInt(scanner.nextLine());

        System.out.println("Enter game release year: ");
        int gameReleaseYear = Integer.parseInt(scanner.nextLine());

        Genre gameGenre = Genre.getGenreFromId(gameGenreId);
        Console gameConsole = Console.getConsoleFromId(gameConsoleId);

        gameInventory.addGame(gameTitle, gameGenre, gameConsole, gameReleaseYear);

        System.out.printf("%s added.", gameTitle);
    }

    public static void listGames(GameInventory gameInventory) {
        List<Game> games = gameInventory.getAllGames();
        System.out.println("Games: ");

        if (games.isEmpty()) {
            System.out.println("No games yet.");
            return;
        }

        for (Game game : games) {
            System.out.println(game.getTitle());
        }
    }

    public static void removeGame(Scanner scanner, GameInventory gameInventory) {
        System.out.println("Remove a game\nEnter game title:");
        String removeGameTitle = scanner.nextLine();

        boolean removeGame = gameInventory.removeGame(removeGameTitle);

        if (removeGame) {
            System.out.printf("%s has been removed.%n", removeGameTitle);
        } else {
            System.out.println("Game not found");
        }
    }

    public static void searchForGame(Scanner scanner, GameInventory gameInventory) {
        System.out.println("Search for a game\nEnter game title:");
        String searchGameTitle = scanner.nextLine();

        Game foundGame = gameInventory.searchForGame(searchGameTitle);

        if (foundGame == null){
            System.out.println("Game not found");
            return;
        } else {
            System.out.println(foundGame);
        }
    }

}
