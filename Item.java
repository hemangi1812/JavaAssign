package Assignments;

public class Item implements Comparable<Item> {
    String itemCode;
    String name;
    double price;
    int quantity;

    Item(String itemCode, String name, double price, int quantity) {
        this.itemCode = itemCode;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    @Override
    public int compareTo(Item other) {
        return Double.compare(this.price, other.price);
    }

    @Override
    public String toString() {
        return itemCode + " | " + name + " | Price: ₹" + price + " | Qty: " + quantity;
    }
}