public class Instrument {
    private String name;
    private double price;
    private boolean onSale;

    public Instrument(String name, double price, boolean onSale) {
        this.name = name;
        this.price = price;
        this.onSale = onSale;
    }
    public String getName() { return name; }
    public boolean isOnSale() { return onSale; }
    public void setOnSale(boolean onSale) { this.onSale = onSale; }

    public double getPrice() {                 // onSale: 15% lebih murah
        return onSale ? price * 0.85 : price;
    }
    public double getEmployeePrice() {         // 75% dari harga awal
        return price * 0.75;
    }
}

public class StringInstrument extends Instrument {
    private int numStrings;
    public StringInstrument(String name, double price, boolean onSale, int numStrings) {
        super(name, price, onSale);
        this.numStrings = numStrings;
    }
    public int getNumStrings() { return numStrings; }
}

public class Guitar extends StringInstrument {
    private boolean electric;
    public Guitar(String name, double price, boolean onSale, boolean electric) {
        super(name, price, onSale, 6);
        this.electric = electric;
    }
    public boolean isElectric() { return electric; }
}