/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package refind.founditems;
import java.util.ArrayList;
import java.util.Iterator;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

/**
 *
 * @author Adhithyan Oddat Shijan
 */
public class FoundItemManager implements ItemOperations {

    private ArrayList<FoundItem> foundItems;
    private int nextId = 1;
    private static final String FILE_NAME = "found_items.dat";
    private boolean loadFailed = false;
    

    // Constructor
public FoundItemManager() {
    foundItems = new ArrayList<>();
    loadItems();
}
    
// Automatically generate a unique found item ID
public String generateItemId() {

    String itemId = "F" + nextId;

    // Check whether the ID already exists
    while (searchItem(itemId) != null) {
        nextId++;
        itemId = "F" + nextId;
    }

    nextId++;

    return itemId;
}


    // Add a new item
    @Override
    public boolean addItem(FoundItem item) {
        if (searchItem(item.getItemId()) != null) {
            return false;
        }

        foundItems.add(item);
        return true;
    }

    // Display all items
    @Override
    public ArrayList<FoundItem> displayItems() {
        return new ArrayList<>(foundItems);
    }

    // Search for an item by ID
    @Override
    public FoundItem searchItem(String itemId) {
        for (FoundItem item : foundItems) {
            if (item.getItemId().equalsIgnoreCase(itemId)) {
                return item;
            }
        }

        return null;
    }
    
    // Search for items by name or ID
    public ArrayList<FoundItem> searchItems(String keyword) {

        ArrayList<FoundItem> results = new ArrayList<>();

        for (FoundItem item : foundItems) {

            if (item.getItemId().equalsIgnoreCase(keyword)
                    || item.getItemName().toLowerCase()
                            .contains(keyword.toLowerCase())) {

                results.add(item);
            }
        }

        return results;
    }

    // Update an existing item
    @Override
    public boolean updateItem(FoundItem item) {
        for (int i = 0; i < foundItems.size(); i++) {
            if (foundItems.get(i).getItemId()
                    .equalsIgnoreCase(item.getItemId())) {

                foundItems.set(i, item);
                return true;
            }
        }

        return false;
    }

    // Delete an item using Iterator
    @Override
    public boolean deleteItem(String itemId) {
        Iterator<FoundItem> it = foundItems.iterator();

        while (it.hasNext()) {
            FoundItem item = it.next();

            if (item.getItemId().equalsIgnoreCase(itemId)) {
                it.remove();
                return true;
            }
        }

        return false;
    }
    
// Save found items and the ID counter to a file
public void saveItems() throws IOException {
    
    if (loadFailed) {
    throw new IOException("Existing saved data could not be loaded.");
}

    try (FileOutputStream fos = new FileOutputStream(FILE_NAME);
         ObjectOutputStream oos = new ObjectOutputStream(fos)) {

        // Write the ArrayList of found items
        oos.writeObject(foundItems);

        // Save the next available item ID
        oos.writeInt(nextId);
    }
}

// Load saved found items and the ID counter
@SuppressWarnings("unchecked")
public void loadItems() {

    File file = new File(FILE_NAME);

    // Check whether a saved file exists
    if (!file.exists()) {
        return;
    }

    try (FileInputStream fis = new FileInputStream(file);
         ObjectInputStream ois = new ObjectInputStream(fis)) {

        // Read the saved ArrayList
        ArrayList<FoundItem> savedItems =
                (ArrayList<FoundItem>) ois.readObject();

        // Read the saved ID counter
        int savedNextId = ois.readInt();

        foundItems = savedItems;
        nextId = savedNextId;

    } catch (IOException | ClassNotFoundException |
             ClassCastException e) {

        loadFailed = true;

        javax.swing.JOptionPane.showMessageDialog(null,
                "Unable to load saved found items.");
    }
}


}
