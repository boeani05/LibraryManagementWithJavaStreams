import java.util.*;
import java.util.stream.Collectors;

public class LibraryManagement {
    private final List<Book> books = new ArrayList<>();

    public LibraryManagement() {
        Book echoesOfTheIronSky = new Book("Echoes of the Iron Sky", "Mara V. Renfield", 2011, "Sci-Fi", true);
        Book theQuietOrchard = new Book("The Quiet Orchard", "Leonhard Kessler", 1996, "Drama", false);
        Book ashesBeneathTheRiverstoneBridge = new Book("Ashes Beneath the Riverstone Bridge", "Emilia Hart", 2020, "Mystery", true);
        Book wolvesOfTheBlackMeridian = new Book("Wolves of the Black Meridian", "D.C. Hollow", 2014, "Fantasy", true);
        Book framesOfAForgottenLens = new Book("Frames of a Forgotten Lens", "Ingo Falk", 1988, "Literary Fiction", false);
        Book sirensInTheStatic = new Book("Sirens in the Static", "Helen Grant", 2023, "Cyberpunk", true);
        Book theCartographersBloodline = new Book("The Cartographer’s Bloodline", "Rafael Donati", 2017, "Historical Thriller", true);
        Book harvestOfGlass = new Book("Harvest of Glass", "Petra Leclerc", 2005, "Dark Fantasy", false);
        Book binaryHearts = new Book("Binary Hearts", "Jonas Eich", 2010, "Romance / Sci-Fi", true);
        Book theLastMarbleCity = new Book("The Last Marble City", "Nadia Charron", 1999, "Post-Apocalyptic", false);

        books.add(echoesOfTheIronSky);
        books.add(theQuietOrchard);
        books.add(ashesBeneathTheRiverstoneBridge);
        books.add(wolvesOfTheBlackMeridian);
        books.add(framesOfAForgottenLens);
        books.add(sirensInTheStatic);
        books.add(theCartographersBloodline);
        books.add(harvestOfGlass);
        books.add(binaryHearts);
        books.add(theLastMarbleCity);
    }

    public void listAllBooks() {
        books.stream()
                .forEach(System.out::println);
    }

    public void findBookByAuthor(String author) {
        String foundBook = books.stream()
                .filter(book -> author.equals(book.author()))
                .map(Book::title)
                .findFirst()
                .orElse("A book with this author does not exist.");

        System.out.println(foundBook);
    }

    public void sortBooksByReleaseYear() {
        books.stream()
                .sorted(Comparator.comparingInt(Book::publicationYear))
                .forEach(System.out::println);
    }

    public void getTitlesAsList() {
        books.stream()
                .map(Book::title)
                .forEach(s -> System.out.println("Title: " + s + "\n"));
    }

    public void booksPerGenre() {
        Map<String, Long> booksCountPerGenre = books.stream()
                .collect(Collectors.groupingBy(
                        Book::genre,
                        Collectors.counting()
                ));

        booksCountPerGenre.forEach((genre, count) -> System.out.println(genre + ": " + count + "x"));
    }

    public void findOldestBook() {
        Optional<Book> oldestBook = books.stream()
                .min(Comparator.comparingInt(Book::publicationYear));

        oldestBook
                .ifPresentOrElse(book -> System.out.println("Oldest Book: " + book.title()), () -> System.out.println("No books found!"));
    }

    public void doesBookExist(String title) {
        books.stream()
                .map(Book::title)
                .filter(bookTitle -> bookTitle.equals(title))
                .findFirst()
                .ifPresentOrElse(bookTitle -> System.out.println("Yes, " + title + " does exist!"), () -> System.out.println("Book with this title does not exist!"));
    }

    public void sortBooksByYear(int year) {
        books.stream()
                .filter(book -> book.publicationYear() >= year)
                .sorted(Comparator.comparingInt(Book::publicationYear))
                .forEach(book -> System.out.println(book));
    }

    public void returnThreeBooksOfGenre(String genre) {
        List<String> topGenres = new ArrayList<>();

        topGenres = books.stream()
                .filter(book -> book.genre().equals(genre))
                .map(Book::title)
                .limit(3)
                .toList();

        if (topGenres.isEmpty()) {
            System.out.println("No books found!");
        } else {
            System.out.println("Top " + topGenres.size() + " book(s) with genre " + genre + ": ");
            topGenres.forEach(System.out::println);
        }
    }
}
