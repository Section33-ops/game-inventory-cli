import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FileGameInventory gameInventory = new FileGameInventory();

        boolean isRunning = true;

        gameInventory.getGamesFromFile();

        while (isRunning) {
            System.out.println("\nGame Inventory CLI");
            System.out.println("Choose an option(1 - 5):");
            System.out.println("1. List all games \n2. Add Game \n3. Remove Game \n4. Search for Game \n5. Exit");
            int usrOption = intInputValidator(scanner);

            switch (usrOption) {
                case 1 -> listGames(gameInventory);
                case 2 -> addGame(scanner, gameInventory);
                case 3 -> removeGame(scanner, gameInventory);
                case 4 -> searchForGame(scanner, gameInventory);
                case 5 -> isRunning = false;
                default -> System.out.println("Invalid option. Please choose 1 - 5.");
            }
        }
    }

    public static void addGame(Scanner scanner, GameRepository gameInventory) {
        System.out.println("Add Game");

        System.out.println("Enter game title: ");
        String gameTitle = scanner.nextLine();

        System.out.println("1. ACTION | 2. RPG |  3. SHOOTER | 4. SPORTS | 5. OTHER");
        System.out.println("Enter game genre(1 - 5): ");
        int gameGenreId = intInputValidator(scanner, 1, 5);

        System.out.println("1. PC | 2. PS5 | 3. XBOX | 4. SWITCH | 5. OTHER");
        System.out.println("Enter game console(1 - 5): ");
        int gameConsoleId = intInputValidator(scanner, 1, 5);

        System.out.println("Enter game release year: ");
        int gameReleaseYear = intInputValidator(scanner, 1958, 2027);

        Genre gameGenre = Genre.getGenreFromId(gameGenreId);
        Console gameConsole = Console.getConsoleFromId(gameConsoleId);

        gameInventory.addGame(gameTitle, gameGenre, gameConsole, gameReleaseYear);

        System.out.printf("%s added.", gameTitle);
    }

    public static void listGames(GameRepository gameInventory) {
        Map<Integer, Game> games = gameInventory.getAllGames();
        System.out.println("Games: ");

        if (games.isEmpty()) {
            System.out.println("No games yet.");
            return;
        }

        for (Map.Entry<Integer, Game> gameEntry : games.entrySet()) {
            System.out.println(gameEntry.getValue().getTitle());
        }
    }

    public static void removeGame(Scanner scanner, GameRepository gameInventory) {
        System.out.println("Remove a game\nEnter game title:");
        String removeGameTitle = scanner.nextLine();

        boolean removeGame = gameInventory.removeGame(removeGameTitle);

        if (removeGame) {
            System.out.printf("%s has been removed.%n", removeGameTitle);
        } else {
            System.out.println("Game not found");
        }
    }

    public static void searchForGame(Scanner scanner, GameRepository gameInventory) {
        System.out.println("Search for a game\nEnter game title:");
        String searchGameTitle = scanner.nextLine();

        Game foundGame = gameInventory.searchForGame(searchGameTitle);

        if (foundGame == null) {
            System.out.println("Game not found");
            return;
        } else {
            System.out.println(foundGame);
        }
    }

    private static int intInputValidator(Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter digits only.");
            }
        }
    }

    private static int intInputValidator(Scanner scanner, int min, int max) {
        while (true) {
                int input = intInputValidator(scanner);
                if (input > max || input < min) {
                    System.out.println("Must be between " + min + " and " + max);
                    continue;
                }
                return input;
        }

    }

}
