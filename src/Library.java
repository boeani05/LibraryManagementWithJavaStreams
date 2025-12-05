import java.util.InputMismatchException;
import java.util.Scanner;

public class Library {
    public static void main(String[] args) {
        LibraryManagement management = new LibraryManagement();
        boolean doesLoopContinue = true;
        Scanner scanner = new Scanner(System.in);
        int menuInput;

        while (doesLoopContinue) {
            System.out.println("""
                    1. List all Books
                    2. Find book by Author
                    3. Sort books by Release Year
                    4. List all Titles
                    5. List books/genre
                    6. List oldest Book
                    7. Check, if Book exists
                    8. Sort books by Year
                    9. Return Top Three books of Genre
                    10. Exit
                    """);


            while (true) {
                try {
                    menuInput = scanner.nextInt();
                    break;
                } catch (InputMismatchException e) {
                    System.err.println("Please enter a valid input!");
                }
                finally {
                    scanner.nextLine();
                }
            }

            switch (menuInput) {
                case 1:
                    management.listAllBooks();
                    break;
                case 2:
                    String lookForAuthor;
                    System.out.println("=== Enter the author you would like to look for ===");

                    lookForAuthor = scanner.nextLine();

                    management.findBookByAuthor(lookForAuthor);
                    break;
                case 3:
                    management.sortBooksByReleaseYear();
                    break;
                case 4:
                    management.getTitlesAsList();
                    break;
                case 5:
                    management.booksPerGenre();
                    break;
                case 6:
                    management.findOldestBook();
                    break;
                case 7:
                    String lookForBook;
                    System.out.println("=== What book would you like to check ===");

                    lookForBook = scanner.nextLine();

                    management.doesBookExist(lookForBook);
                    break;
                case 8:
                    int sortByYear;
                    System.out.println("=== Enter the year you would like the books for ===");

                    while (true) {
                        try {
                            sortByYear = scanner.nextInt();
                            break;
                        } catch (InputMismatchException e) {
                            System.err.println("This is not a valid year!");
                        } finally {
                            scanner.nextLine();
                        }
                    }

                    management.sortBooksByYear(sortByYear);
                    break;
                case 9:
                    String booksWithGenre;

                    System.out.println("=== What genre would you like to see the books for ===");

                    booksWithGenre = scanner.nextLine();

                    management.returnThreeBooksOfGenre(booksWithGenre);
                    break;
                case 10:
                    scanner.close();
                    doesLoopContinue = false;
                    break;
                default:
                    System.out.println("Enter valid option!");
            }
        }
    }
}
