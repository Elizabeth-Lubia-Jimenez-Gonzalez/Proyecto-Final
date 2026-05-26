package com.lubiasystem.projectshoestorearchives.clases;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class ShoeStore {

    protected String brand;
    protected double basePrice;
    protected String dateRegistration;

    public ShoeStore(String brand, double basePrice) {
        this.brand = brand;
        this.basePrice = basePrice;

        LocalDateTime ahora = LocalDateTime.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        this.dateRegistration = ahora.format(formato);
    }
    public abstract double calculateFinalPrice();

    @Override
    public String toString() {
        return String.format("[%s] %s [%s] -> Precio: $%.2f",
                dateRegistration, brand, this.getClass().getSimpleName(), calculateFinalPrice());
    }
}
