package praktikum2.soal2;

public class Coffee {
    public String name;
    public String size;
    public double price;

    private String buyer;

    public void displayInfo() {
        System.out.println("Nama Kopi: " + this.name);
        System.out.println("Ukuran: " + this.size);
        System.out.println("Harga: Rp. " + this.price);
    }

    public void setBuyer(String buyer) {
        this.buyer = buyer;
    }

    public String getBuyer() {
        return this.buyer;
    }

    public double getTax() {
        double taxRate = 0.11;
        return this.price * taxRate;
    }
}