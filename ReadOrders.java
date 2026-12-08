package Assignments;

import java.io.FileReader;
import java.io.IOException;

public class ReadOrders {
    public static void main(String[] args) {
        FileReader reader = null;
        int orderCount = 0;

        try {
            reader = new FileReader("tiffin_orders.txt");
            System.out.println("=== tiffin_orders.txt ===");
            int ch;
            while ((ch = reader.read()) != -1) {
                char character = (char) ch;
                System.out.print(character);
                if (character == '\n') {
                    orderCount++;
                }
            }
            System.out.println("\nNumber of orders: " + orderCount);
        } catch (IOException e) {
            System.out.println("Error reading tiffin_orders.txt: " + e.getMessage());
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    System.out.println("Error closing FileReader: " + e.getMessage());
                }
            }
        }
    }
}