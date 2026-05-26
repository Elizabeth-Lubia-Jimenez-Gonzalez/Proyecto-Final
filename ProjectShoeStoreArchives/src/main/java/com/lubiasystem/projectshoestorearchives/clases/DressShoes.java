package com.lubiasystem.projectshoestorearchives.clases;

public class DressShoes extends ShoeStore {

    public DressShoes(String brand, double basePrice) {
        super(brand, basePrice);
    }

    @Override
    public double calculateFinalPrice() {
        return basePrice + 150;
    }
}