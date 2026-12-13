public enum Genre {

    ACTION(1), RPG(2), SHOOTER(3), SPORTS(4), OTHER(5);

    private final int genreId;

    Genre(int genreId) {
        this.genreId = genreId;
    }

    public int getGenreId() {
        return genreId;
    }

    public static Genre getGenreFromId(int id) {
        for (Genre genre : Genre.values()) {
            if (id == genre.getGenreId()) {
                return genre;
            }
        }
        return OTHER;
    }

}
