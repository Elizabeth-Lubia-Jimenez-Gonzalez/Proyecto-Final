package com.lubiasystem.projectshoestorearchives.clases;

public class Boots extends ShoeStore {

    public Boots(String brand, double BasePrice) {
        super(brand, BasePrice);
    }
    @Override
    public double calculateFinalPrice() {
        return basePrice * 1.15;
    }
}

