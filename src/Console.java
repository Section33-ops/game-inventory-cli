public enum Console {

    PC(1), PS5(2), XBOX(3), SWITCH(4), OTHER(5);

    private final int consoleId;

    Console(int consoleId) {
        this.consoleId = consoleId;
    }

    public int getConsoleId() {
        return this.consoleId;
    }

    public static Console getConsoleFromId(int id) {
        for (Console console : Console.values()) {
            if (id == console.getConsoleId()){
                return console;
            }
        }
        return OTHER;
    }
}
