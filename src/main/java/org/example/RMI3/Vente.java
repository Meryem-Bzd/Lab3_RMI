package org.example.RMI3;
import java.io.Serializable;
import java.time.LocalDate;

public class Vente implements Serializable {
    private String saleId;
    private String product;
    private String region;
    private double amount;
    private LocalDate date;

    public Vente(String saleId, String product, String region, double amount, LocalDate date) {
        this.saleId = saleId;
        this.product = product;
        this.region = region;
        this.amount = amount;
        this.date = date;
    }

    // Getters
    public String getRegion() { return region; }
    public double getAmount() { return amount; }
    public String getProduct() { return product; }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s: %.2f€ (%s)", saleId, product, region, amount, date);
    }
}