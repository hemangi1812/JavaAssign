package Assignments;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class HardwareStock {
    public static void main(String[] args) {
        // Task 1: Store 8 hardware items in a HashMap<String, Item> keyed by itemCode
        Map<String, Item> hashStock = new HashMap<>();
        hashStock.put("HW-101", new Item("HW-101", "Claw Hammer", 320.0, 18));
        hashStock.put("HW-102", new Item("HW-102", "Cordless Drill", 2450.0, 6));
        hashStock.put("HW-103", new Item("HW-103", "PVC Pipe Cutter", 185.0, 0));
        hashStock.put("HW-104", new Item("HW-104", "Adjustable Wrench", 410.0, 9));
        hashStock.put("HW-105", new Item("HW-105", "Steel Measuring Tape", 150.0, 25));
        hashStock.put("HW-106", new Item("HW-106", "Angle Grinder", 1890.0, 0));
        hashStock.put("HW-107", new Item("HW-107", "Screwdriver Set", 540.0, 7));
        hashStock.put("HW-108", new Item("HW-108", "Spirit Level", 275.0, 14));

        System.out.println("=== Task 1: Lookup & Stock Update ===");
        String[] lookupCodes = {"HW-101", "HW-105", "HW-999"};
        for (String code : lookupCodes) {
            Item found = hashStock.get(code);
            if (found != null) {
                System.out.println("Found: " + found);
            } else {
                System.out.println("Item not found");
            }
        }

        String restockCode = "HW-105";
        if (hashStock.containsKey(restockCode)) {
            Item target = hashStock.get(restockCode);
            target.quantity += 25;
            System.out.println("Updated quantity (+25) -> " + target);
        }

        // Task 2: Switch to LinkedHashMap and print with entrySet() in insertion order
        Map<String, Item> stock = new LinkedHashMap<>();
        stock.put("HW-101", new Item("HW-101", "Claw Hammer", 320.0, 18));
        stock.put("HW-102", new Item("HW-102", "Cordless Drill", 2450.0, 6));
        stock.put("HW-103", new Item("HW-103", "PVC Pipe Cutter", 185.0, 0));
        stock.put("HW-104", new Item("HW-104", "Adjustable Wrench", 410.0, 9));
        stock.put("HW-105", new Item("HW-105", "Steel Measuring Tape", 150.0, 50));
        stock.put("HW-106", new Item("HW-106", "Angle Grinder", 1890.0, 0));
        stock.put("HW-107", new Item("HW-107", "Screwdriver Set", 540.0, 7));
        stock.put("HW-108", new Item("HW-108", "Spirit Level", 275.0, 14));

        System.out.println("\n=== Task 2: LinkedHashMap Stock (Insertion Order) ===");
        for (Map.Entry<String, Item> entry : stock.entrySet()) {
            Item item = entry.getValue();
            System.out.println("Key: " + entry.getKey() + " | Name: " + item.name +
                               " | Price: ₹" + item.price + " | Qty: " + item.quantity);
        }

        // Task 3: Remove items with quantity == 0 using Iterator.remove()
        System.out.println("\n=== Task 3: Remove Zero-Quantity Items ===");
        System.out.println("Map size before removal: " + stock.size());

        Iterator<Entry<String, Item>> iterator;
		Iterator<Entry<String, Item>> Iterator = iterator = stock.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, Item> entry = iterator.next();
            if (entry.getValue().quantity == 0) {
                System.out.println("Removing out-of-stock item: " + entry.getValue());
                iterator.remove();
            }
        }

        System.out.println("Map size after removal: " + stock.size());

        // Task 4: Copy items with quantity <= 10 to ArrayList<Item> and sort by price
        System.out.println("\n=== Task 4: Restock Report (Qty <= 10, Cheapest First) ===");
        List<Item> restockList = new ArrayList<>();
        for (Map.Entry<String, Item> entry : stock.entrySet()) {
            Item item = entry.getValue();
            if (item.quantity <= 10) {
                restockList.add(item);
            }
        }

        Collections.sort(restockList);

        for (Item item : restockList) {
            System.out.println(item);
        }
    }
}