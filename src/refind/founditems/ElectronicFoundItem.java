/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package refind.founditems;

/**
 *
 * @author Adhithyan Oddat Shijan
 */
public class ElectronicFoundItem extends FoundItem {
     private static final long serialVersionUID = 1L;

    // Additional attributes
    private String brand;
    private String model;

    // Constructor
    public ElectronicFoundItem(String itemId, String itemName,
            String category, String dateFound,
            String locationFound, String condition,
            String storageLocation, String description,
            String brand, String model) {

        super(itemId, itemName, category, dateFound,
                locationFound, condition,
                storageLocation, description);

        this.brand = brand;
        this.model = model;
    }

    // Getter methods
    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    // Setter methods
    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    // Overriding the parent class method
    @Override
    public String displayDetails() {
        return super.displayDetails()
                + "\nBrand: " + brand
                + "\nModel: " + model;
    }
}
