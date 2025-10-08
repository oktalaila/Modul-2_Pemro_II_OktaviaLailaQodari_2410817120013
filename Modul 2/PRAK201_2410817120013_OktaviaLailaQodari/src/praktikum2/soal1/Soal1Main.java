package praktikum2.soal1;

public class Soal1Main {
    public static void main(String[] args) {
        Fruit apple = new Fruit("Apel", 0.4, 7000.0);
        Fruit mango = new Fruit("mangga", 0.2, 3500.0);
        Fruit avocado = new Fruit("alpukat", 0.25, 10000.0);

        apple.setQuantityPurchased(40.0);
        apple.displayInfo();

        mango.setQuantityPurchased(15.0);
        mango.displayInfo();

        avocado.setQuantityPurchased(12.0);
        avocado.displayInfo();
    }
}