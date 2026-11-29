/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package refind.founditems;
import java.util.ArrayList;

/**
 *
 * @author Adhithyan Oddat Shijan
 */
public interface ItemOperations {

    // Add a new found item
    boolean addItem(FoundItem item);

    // Display all found items
    ArrayList<FoundItem> displayItems();

    // Search for an item by ID
    FoundItem searchItem(String itemId);

    // Update an existing item
    boolean updateItem(FoundItem item);

    // Delete an item by ID
    boolean deleteItem(String itemId);
}
