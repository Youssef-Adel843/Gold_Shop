/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject2;

public class Project {

    public class MainSystem {

    private Product[] products;
    private GoldPrice goldPrice;
    private int productCount;

    public MainSystem() {
        products = new Product[1000];
        goldPrice = new GoldPrice();
        productCount = 0;
    }

    // Add product to the system
    public void addProduct(Product product) {
        if (productCount < products.length) {
            products[productCount] = product;
            productCount++;
            System.out.println("Product added successfully.");
        } else {
            System.out.println("System is full.");
        }
    }

    // Search for a product using its serial number
    public Product searchProduct(String serialNumber) {
        for (int i = 0; i < productCount; i++) {
            if (products[i].getSerialNumber().equals(serialNumber)) {
                return products[i];
            }
        }
        return null;
    }

    // Display all products
    public void displayAllProducts() {
        for (int i = 0; i < productCount; i++) {
            products[i].displayInfo();
        }
    }

    // Calculate product price
    public double calculatePrice(Product product) {
        double goldValue = product.getWeight()
                * goldPrice.getPrice(product.getKarat());

        return goldValue + product.getMakingCharge();
    }

    // Update gold price
    public void updateGoldPrice(int karat, double price) {
        goldPrice.updatePrice(karat, price);
    }

    // Check if product exists
    public boolean productExists(String serialNumber) {
        return searchProduct(serialNumber) != null;
    }

    // Get total number of products
    public int getProductCount() {
        return productCount;
    }
}
}
