/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ciitinda;

/**
 *
 * @author Allen
 */
public class Listing {
    private int id;
    private String title;
    private String description;
    private double price;
    private String category;
    private int quantity; // -1 means "not tracked"
    private boolean available;
    private String building;
    private String spot; // optional
    private String ownerUsername;

    public Listing(String title, String description, double price, String category,
                   int quantity, boolean available, String building,
                   String spot, String ownerUsername) {
        this.title = title;
        this.description = description;
        this.price = price;
        this.category = category;
        this.quantity = quantity;
        this.available = available;
        this.building = building;
        this.spot = spot;
        this.ownerUsername = ownerUsername;
    }
    
    private byte[] photo;

    public byte[] getPhoto() { return photo; }
    public void setPhoto(byte[] photo) { this.photo = photo; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }
    public int getQuantity() { return quantity; }
    public boolean isAvailable() { return available; }
    public String getBuilding() { return building; }
    public String getSpot() { return spot; }
    public String getOwnerUsername() { return ownerUsername; }
}
