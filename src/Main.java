import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\nGame Inventory CLI");
            System.out.println("Choose an option(1 - 5):");
            System.out.println("1. List all games \n2. Add Game \n3. Remove Game \n4. Search for Game \n5. Exit");
            int usrOption = Integer.parseInt(scanner.nextLine());

            switch (usrOption){
                case 1 -> listGames();
                case 2 -> addGame(scanner);
                case 3 -> removeGame(scanner);
                case 4 -> searchForGame(scanner);
                case 5 -> isRunning = false;
                default -> System.out.println("Invalid option. Please choose 1 - 4.");
            }
        }
    }

    private static ArrayList<Game> games = new ArrayList<>();

    public static void addGame(Scanner scanner) {

        System.out.println("Add Game");

        System.out.println("Enter game title: ");
        String gameTitle = scanner.nextLine();

        System.out.println("Enter game genre: ");
        String gameGenre = scanner.nextLine();

        System.out.println("Enter game console: ");
        String gameConsole = scanner.nextLine();

        System.out.println("Enter game release year: ");
        int gameReleaseYear = Integer.valueOf(scanner.nextLine());

        Game game = new Game(gameTitle, gameGenre, gameConsole, gameReleaseYear);

        saveGame(game);

        System.out.printf("%s added.", game.title);
    }

    public static void listGames() {
        System.out.println("Games: ");

        if (games.isEmpty()) {
            System.out.println("No games yet.");
            return;
        }

        for (Game game : games) {
            System.out.println(game.title);
        }
    }

    public static void searchForGame(Scanner scanner) {
        System.out.println("Search for a game\nEnter game title:");
        String searchGameTitle = scanner.nextLine();

        if (games.isEmpty()){
            System.out.println("No games yet");
            return;
        }

        for (Game game : games) {
            if (game.title.equalsIgnoreCase(searchGameTitle)){
                System.out.println();
                System.out.println(game);
                return;
            }
        }

        System.out.println("Game not found.");
    }

    public static void removeGame(Scanner scanner) {
        System.out.println("Remove a game\nEnter game title:");
        String removeGameTitle = scanner.nextLine();

        boolean hasRemoved = games.removeIf(game -> game.title.equalsIgnoreCase(removeGameTitle));

        if (hasRemoved) {
            System.out.printf("%s has been removed.%n", removeGameTitle);
        } else {
            System.out.println("Game not found");
        }

    }

    public static void saveGame(Game game) {
        games.add(game);
    }
}
