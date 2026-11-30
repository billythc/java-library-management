import java.util.ArrayList;
import java.util.List;

/**
 * A generic catalog to manage items of type T.
 * @param <T> The type of library item (must extend LibraryItem)
 */
public class LibraryCatalog<T extends LibraryItem> {
    private List<T> items;

    public LibraryCatalog() {
        this.items = new ArrayList<>();
    }

    // Method to add an item
    public void addItem(T item) {
        items.add(item);
        System.out.println("Item added successfully.");
    }

    // Method to remove an item by ID with error handling
    public void removeItem(String itemID) throws Exception {
        boolean removed = items.removeIf(item -> item.getItemID().equals(itemID));

        if (!removed) {
            throw new Exception("Error: Item with ID '" + itemID + "' not found in the catalog.");
        } else {
            System.out.println("Item removed successfully.");
        }
    }

    // Method to display all items
    public void displayCatalog() {
        if (items.isEmpty()) {
            System.out.println("The catalog is currently empty.");
        } else {
            System.out.println("\n--- Current Library Catalog ---");
            for (T item : items) {
                System.out.println(item);
            }
        }
    }
}