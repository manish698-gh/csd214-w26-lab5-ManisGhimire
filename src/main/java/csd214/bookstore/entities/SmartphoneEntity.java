package csd214.bookstore.entities;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
@DiscriminatorValue("SMARTPHONE")
public class SmartphoneEntity extends ElectronicsEntity {
    private int cameraMP;

    // No-arg constructor (REQUIRED by JPA!)
    public SmartphoneEntity() {}

    // Loaded constructor
    public SmartphoneEntity(String brand, int warrantyMonths, int cameraMP, double price) {
        super(brand, warrantyMonths, price);  // Call ElectronicsEntity constructor
        this.cameraMP = cameraMP;
        setName(brand + " " + cameraMP + "MP Smartphone");  // Update name
    }

    // Getters and setters
    public int getCameraMP() { return cameraMP; }
    public void setCameraMP(int cameraMP) { this.cameraMP = cameraMP; }

    // Identity logic using productId (Business Key)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SmartphoneEntity)) return false;
        SmartphoneEntity that = (SmartphoneEntity) o;
        return getProductId() != null &&
                getProductId().equals(that.getProductId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "SmartphoneEntity{" +
                "brand='" + getBrand() + '\'' +
                ", warrantyMonths=" + getWarrantyMonths() +
                ", cameraMP=" + cameraMP +
                ", price=" + getPrice() +
                ", productId='" + getProductId() + '\'' +
                ", name='" + getName() + '\'' +
                '}';
    }
}