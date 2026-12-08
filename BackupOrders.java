package Assignments;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class BackupOrders {
    public static void main(String[] args) {
        FileInputStream in = null;
        FileOutputStream out = null;

        try {
            in = new FileInputStream("tiffin_orders.txt");
            out = new FileOutputStream("tiffin_backup.txt");

            int byteRead;
            int bytesCopied = 0;
            while ((byteRead = in.read()) != -1) {
                out.write(byteRead);
                bytesCopied++;
            }
            System.out.println("Copied " + bytesCopied + " bytes to tiffin_backup.txt");
        } catch (IOException e) {
            System.out.println("Error copying file: " + e.getMessage());
        } finally {
            if (in != null) {
                try {
                    in.close();
                } catch (IOException e) {
                    System.out.println("Error closing FileInputStream: " + e.getMessage());
                }
            }
            if (out != null) {
                try {
                    out.close();
                } catch (IOException e) {
                    System.out.println("Error closing FileOutputStream: " + e.getMessage());
                }
            }
        }
    }
}