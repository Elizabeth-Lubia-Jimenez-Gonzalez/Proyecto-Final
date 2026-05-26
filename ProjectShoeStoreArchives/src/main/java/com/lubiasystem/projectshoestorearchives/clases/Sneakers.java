package com.lubiasystem.projectshoestorearchives.clases;

public class Sneakers extends ShoeStore {

    public Sneakers(String brand, double basePrice) {
        super(brand, basePrice);
    }
    @Override
    public double calculateFinalPrice() {
        return basePrice * 0.90;
    }
}
