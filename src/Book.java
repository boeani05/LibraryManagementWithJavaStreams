public record Book(String title, String author, int publicationYear, String genre, boolean isAvailable) {
    @Override
    public String toString() {
        return String.format("""
                Title: %s (%d)
                Author: %s
                Genre: %s
                Available: %b
                """,
                title,
                publicationYear,
                author,
                genre,
                isAvailable
                );
    }
}
