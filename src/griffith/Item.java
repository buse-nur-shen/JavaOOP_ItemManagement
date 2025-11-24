package griffith;

public class Item {

	private String name; // The name of the product
	private double basePrice; // The price of the product
	private double vat; // The VAT rate of the product

    // Constructor for the Item class. Takes the name, base price, and VAT rate of the product.
	public Item(String name, double basePrice, double vat) {
		this.name = name;
		this.basePrice = basePrice;
		this.vat = vat;
	}
	
    // Calculates the sale price of the product.
	public double salePrice() {
        return basePrice + (basePrice * vat / 100);
    }

	public String getName() {
		return name;
	}

	public double getBasePrice() {
		return basePrice;
	}

	public double getVat() {
		return vat;
	}

}
