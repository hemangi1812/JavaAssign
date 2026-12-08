package Assignments;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ParkingApp {
    public static void main(String[] args) {
        // Task 1: Start one meter with new Thread(meter).start()
        System.out.println("=== Task 1: Single Meter Start ===");
        ParkingMeter singleMeter = new ParkingMeter("Bay-1", 10, 200);
        Thread singleThread = new Thread(singleMeter);
        singleThread.start();
        try {
            singleThread.join();
        } catch (InterruptedException e) {
            System.out.println("Main interrupted waiting for singleThread: " + e.getMessage());
        }

        // Task 2: Observe NEW, TIMED_WAITING, and TERMINATED states
        System.out.println("\n=== Task 2: Thread Lifecycle States ===");
        ParkingMeter stateMeter = new ParkingMeter("Bay-1", 10, 600);
        Thread stateThread = new Thread(stateMeter);

        System.out.println("Before start(): " + stateThread.getState());
        stateThread.start();

        try {
            Thread.sleep(500);
            System.out.println("After 500ms (during sleep): " + stateThread.getState());
            stateThread.join();
            System.out.println("After join(): " + stateThread.getState());
        } catch (InterruptedException e) {
            System.out.println("Main interrupted during state check: " + e.getMessage());
        }

        // Task 3 & Task 4: Three concurrent bays in two ArrayLists, join(), and write parking_summary.txt
        System.out.println("\n=== Task 3 & 4: Concurrent Bays & Summary File ===");
        List<ParkingMeter> meters = new ArrayList<>();
        meters.add(new ParkingMeter("Bay-1", 10, 1000));
        meters.add(new ParkingMeter("Bay-2", 15, 1500));
        meters.add(new ParkingMeter("Bay-3", 20, 2000));

        List<Thread> threads = new ArrayList<>();
        for (ParkingMeter meter : meters) {
            threads.add(new Thread(meter));
        }

        for (Thread t : threads) {
            t.start();
        }

        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                System.out.println("Main interrupted while joining thread: " + e.getMessage());
            }
        }

        int totalCollected = 0;
        StringBuilder summary = new StringBuilder();
        for (ParkingMeter meter : meters) {
            int bayFee = meter.getFee();
            totalCollected += bayFee;
            summary.append(meter.getBayName()).append(": ₹").append(bayFee).append("\n");
        }
        summary.append("Total collected: ₹").append(totalCollected).append("\n");

        System.out.println("\n--- Summary ---");
        System.out.print(summary.toString());

        FileWriter writer = null;
        try {
            writer = new FileWriter("parking_summary.txt");
            writer.write(summary.toString());
            System.out.println("Wrote summary to parking_summary.txt");
        } catch (IOException e) {
            System.out.println("Error writing parking_summary.txt: " + e.getMessage());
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