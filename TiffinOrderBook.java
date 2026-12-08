package Assignments;

import java.io.FileWriter;
import java.io.IOException;

public class TiffinOrderBook {
    public static void main(String[] args) {
        String[] orders = {
            "Asha Patel,Veg Thali,26,3640",
            "Rohan Shah,Jain Thali,20,2800",
            "Meena Desai,Executive Thali,25,4250",
            "Karan Joshi,Gujarati Thali,15,1950",
            "Pooja Nair,Light Meal,12,1440",
            "Dev Mehta,Special Thali,28,4760"
        };

        FileWriter writer = null;
        try {
            writer = new FileWriter("tiffin_orders.txt");
            for (int i = 0; i < orders.length; i++) {
                writer.write(orders[i] + "\n");
            }
            System.out.println("Wrote " + orders.length + " orders to tiffin_orders.txt");
        } catch (IOException e) {
            System.out.println("Error writing tiffin_orders.txt: " + e.getMessage());
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                    System.out.println("Error closing FileWriter: " + e.getMessage());
                }
            }
        }
    }
}