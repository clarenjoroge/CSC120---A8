
import java.util.Hashtable;
import java.util.Enumeration;

public class Library extends Building implements LibraryRequirements {

    /** Hashtable storing the book collection and their availability status */
    private Hashtable<String, Boolean> collection;

    /** Indicates whether the library has an elevator */
    private boolean hasElevator;

    /**
     * Constructs a Library with the specified parameters.
     * @param name the name of the library
     * @param address the address of the library
     * @param nFloors number of floors
     * @param hasElevator true if the library has an elevator
     */
    public Library(String name, String address, int nFloors, boolean hasElevator) {
        super(name, address, nFloors);
        this.collection = new Hashtable<>();
        this.hasElevator = hasElevator;
        System.out.println("You have built a library: \uD83D\uDCD6");
    }

    /**
     * Overloaded constructor assuming the library does not have an elevator.
     * @param name name of the library
     * @param address address of the library
     * @param nFloors number of floors
     */
    public Library(String name, String address, int nFloors) {
        this(name, address, nFloors, false);
    }

    /**
     * Adds a book to the collection.
     * @param title the book title
     */
    @Override
    public void addTitle(String title) {
        collection.put(title, true);
        System.out.println("Added title: " + title);
    }

    /**
     * Adds a book with optional confirmation message.
     * @param title the book title
     * @param printConfirmation whether to print a confirmation message
     */
    public void addTitle(String title, boolean printConfirmation) {
        collection.put(title, true);
        if (printConfirmation) {
            System.out.println("Added title: " + title);
        }
    }

    /**
     * Removes a book from the collection.
     * @param title the book title
     * @return the removed title, or null if not found
     */
    @Override
    public String removeTitle(String title) {
        if (collection.containsKey(title)) {
            collection.remove(title);
            System.out.println("Removed title: " + title);
            return title;
        } else {
            System.out.println("Title not found: " + title);
            return null;
        }
    }

    /**
     * Checks out a book (sets availability to false).
     * @param title the book title
     */
    @Override
    public void checkOut(String title) {
        if (collection.containsKey(title) && collection.get(title)) {
            collection.replace(title, false);
            System.out.println("Checked out: " + title);
        } else {
            System.out.println("Title is not available for checkout: " + title);
        }
    }

    /**
     * Overloaded checkout method with borrower name.
     * @param title the book title
     * @param borrower the person checking out the book
     */
    public void checkOut(String title, String borrower) {
        if (collection.containsKey(title) && collection.get(title)) {
            collection.replace(title, false);
            System.out.println(borrower + " checked out: " + title);
        } else {
            System.out.println("Sorry " + borrower + ", \"" + title + "\" is not available.");
        }
    }

    /**
     * Returns a book (sets availability to true).
     * @param title the book title
     */
    @Override
    public void returnBook(String title) {
        if (collection.containsKey(title) && !collection.get(title)) {
            collection.replace(title, true);
            System.out.println("Returned: " + title);
        } else {
            System.out.println("Title was not checked out: " + title);
        }
    }

    /**
     * Checks if a book is in the collection.
     * @param title the book title
     * @return true if the book is in the collection
     */
    @Override
    public boolean containsTitle(String title) {
        return collection.containsKey(title);
    }

    /**
     * Checks if a book is available.
     * @param title the book title
     * @return true if available
     */
    @Override
    public boolean isAvailable(String title) {
        return collection.getOrDefault(title, false);
    }

    /**
     * Prints the current collection with availability status.
     */
    @Override
    public void printCollection() {
        System.out.println("Library Collection:");
        Enumeration<String> titles = collection.keys();
        while (titles.hasMoreElements()) {
            String title = titles.nextElement();
            String status = collection.get(title) ? "Available" : "Checked Out";
            System.out.println(" - " + title + " (" + status + ")");
        }
    }

    /**
     * Displays all available options for Library.
     */
    @Override
    public void showOptions() {
        super.showOptions();
        System.out.println(" + addTitle(title)\n + addTitle(title, printConfirmation)\n + removeTitle(title)\n + checkOut(title)\n + checkOut(title, borrower)\n + returnBook(title)\n + containsTitle(title)\n + isAvailable(title)\n + printCollection()");
    }

    /**
     * Controls movement between floors, allowing non-adjacent jumps only if there's an elevator.
     * @param floorNum target floor
     */
    @Override
    public void goToFloor(int floorNum) {
        if (!hasElevator && Math.abs(floorNum - this.activeFloor) > 1) {
            throw new RuntimeException("No elevator: You can only move to adjacent floors.");
        }
        super.goToFloor(floorNum);
    }

    /**
     * Demonstrates Library functionality.
     */
    public static void main(String[] args) {
        Library neilson = new Library("Neilson Library", "7 Neilson Drive", 4, true);
        neilson.showOptions();
        neilson.addTitle("The Lorax by Dr. Seuss");
        neilson.addTitle("1984 by George Orwell", true);
        neilson.printCollection();
        neilson.checkOut("1984 by George Orwell", "Clare");
        neilson.returnBook("1984 by George Orwell");
        neilson.enter();
        neilson.goToFloor(3);
    }
} 
