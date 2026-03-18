package csd214.bookstore.services;

import csd214.bookstore.entities.ProductEntity;
import csd214.bookstore.entities.SmartphoneEntity;
import csd214.bookstore.repositories.IRepository;
import java.util.List;

public class SmartphoneService {
    private final IRepository<ProductEntity> repository;

    public SmartphoneService(IRepository<ProductEntity> repository) {
        this.repository = repository;
    }

    public void upgradeCamera(Long id, int additionalMP) {
        ProductEntity product = repository.findById(id);
        if (product == null) {
            System.out.println("Product not found");
            return;
        }
        if (!(product instanceof SmartphoneEntity)) {
            System.out.println("ID " + id + " is not a smartphone");
            return;
        }
        SmartphoneEntity phone = (SmartphoneEntity) product;
        phone.setCameraMP(phone.getCameraMP() + additionalMP);
        phone.setPrice(phone.getPrice() + (additionalMP * 50));
        repository.save(phone);
        System.out.println("Camera upgraded to " + phone.getCameraMP() + "MP");
    }

    public void extendWarranty(Long id, int extraMonths) {
        ProductEntity product = repository.findById(id);
        if (product == null) {
            System.out.println("Product not found");
            return;
        }
        if (!(product instanceof SmartphoneEntity)) {
            System.out.println("ID " + id + " is not a smartphone");
            return;
        }
        SmartphoneEntity phone = (SmartphoneEntity) product;
        phone.setWarrantyMonths(phone.getWarrantyMonths() + extraMonths);
        phone.setPrice(phone.getPrice() + (extraMonths * 10));
        repository.save(phone);
        System.out.println("Warranty extended to " + phone.getWarrantyMonths() + " months");
    }

    public void applyDiscount(Long id, double discountPercent) {
        ProductEntity product = repository.findById(id);
        if (product == null) {
            System.out.println("Product not found");
            return;
        }
        if (!(product instanceof SmartphoneEntity)) {
            System.out.println("ID " + id + " is not a smartphone");
            return;
        }
        SmartphoneEntity phone = (SmartphoneEntity) product;
        phone.setPrice(phone.getPrice() * (1 - discountPercent/100));
        repository.save(phone);
        System.out.println(discountPercent + "% discount applied. New price: $" + phone.getPrice());
    }

    public void createDemo() {
        SmartphoneEntity phone = new SmartphoneEntity("Samsung", 24, 108, 999.99);
        repository.save(phone);
        System.out.println("Demo phone created with ID: " + phone.getId());
    }

    public void listAll() {
        List<ProductEntity> allProducts = repository.findAll();
        boolean found = false;

        System.out.println("\n--- Smartphones ---");
        for (ProductEntity p : allProducts) {
            if (p instanceof SmartphoneEntity) {
                SmartphoneEntity phone = (SmartphoneEntity) p;
                System.out.println("ID: " + phone.getId() +
                        ", Brand: " + phone.getBrand() +
                        ", Camera: " + phone.getCameraMP() + "MP" +
                        ", Warranty: " + phone.getWarrantyMonths() + "mo" +
                        ", Price: $" + phone.getPrice());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No smartphones found");
        }
    }
}