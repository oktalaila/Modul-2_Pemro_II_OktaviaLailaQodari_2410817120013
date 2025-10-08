package praktikum2.soal1;

import java.text.DecimalFormat;

public class Fruit {
    private String name;
    private double weightPerUnit;
    private double pricePerUnit;
    private double quantityPurchased;

    public Fruit(String name, double weightPerUnit, double pricePerUnit) {
        this.name = name;
        this.weightPerUnit = weightPerUnit;
        this.pricePerUnit = pricePerUnit;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setWeightPerUnit(double weightPerUnit) {
        this.weightPerUnit = weightPerUnit;
    }

    public void setPricePerUnit(double pricePerUnit) {
        this.pricePerUnit = pricePerUnit;
    }

    public void setQuantityPurchased(double kg) {
        this.quantityPurchased = kg;
    }

    public String getName() {
        return name;
    }

    public double getWeightPerUnit() {
        return weightPerUnit;
    }

    public double getPricePerUnit() {
        return pricePerUnit;
    }

    public double getQuantityPurchased() {
        return quantityPurchased;
    }

    private double calculatePriceBeforeDiscount() {
        return (this.quantityPurchased / this.weightPerUnit) * this.pricePerUnit;
    }

    private double calculateDiscount() {
        int discountBlocks = (int) Math.floor(this.quantityPurchased / 4.0);
        double discountAmount = 0;

        if (this.name.equalsIgnoreCase("Apel")) {
            discountAmount = discountBlocks * 560;
        } else if (this.name.equalsIgnoreCase("mangga")) {
            discountAmount = discountBlocks * 280;
        } else if (this.name.equalsIgnoreCase("alpukat")) {
            discountAmount = discountBlocks * 800;
        }
        return discountAmount;
    }

    private double calculateFinalPrice() {
        return calculatePriceBeforeDiscount() - calculateDiscount();
    }

    public void displayInfo() {
        DecimalFormat currencyFormatter = new DecimalFormat("Rp0.00");

        System.out.println("Nama Buah: " + this.name);
        System.out.println("Berat: " + this.weightPerUnit);
        System.out.println("Harga: " + this.pricePerUnit);
        System.out.println("Jumlah Beli: " + this.quantityPurchased + "kg");
        System.out.println("Harga Sebelum Diskon: " + currencyFormatter.format(calculatePriceBeforeDiscount()));
        System.out.println("Total Diskon: " + currencyFormatter.format(calculateDiscount()));
        System.out.println("Harga Setelah Diskon: " + currencyFormatter.format(calculateFinalPrice()));
        System.out.println();
    }
}