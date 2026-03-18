package csd214.bookstore.entities;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("ELECTRONICS")
public abstract class ElectronicsEntity extends ProductEntity {
    private int warrantyMonths;
    private String brand;


    public ElectronicsEntity() {}


    public ElectronicsEntity(String brand, int warrantyMonths, double price) {
        super();
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
        setPrice(price);
        setName(brand + " Smartphone");
    }

    // Getters and setters
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public int getWarrantyMonths() { return warrantyMonths; }
    public void setWarrantyMonths(int warrantyMonths) {
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public String toString() {
        return "ElectronicsEntity{" +
                "brand='" + brand + '\'' +
                ", warrantyMonths=" + warrantyMonths +
                ", price=" + getPrice() +
                ", productId='" + getProductId() + '\'' +
                ", name='" + getName() + '\'' +
                '}';
    }
}