package com.lubiasystem.projectshoestorearchives.clases;

public class Sandals extends ShoeStore {

    public Sandals(String brand, double basePrice) {
        super(brand, basePrice);
    }
    @Override
    public double calculateFinalPrice() {
        return basePrice * 0.80;
    }
}

