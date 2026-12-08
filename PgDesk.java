package Assignments;

public class PgDesk {

    // Task 3: Method declaring a checked exception
    static void validateAge(int age) throws Exception {
        if (age < 17 || age > 60) {
            throw new Exception("Age must be 17 to 60");
        }
    }

    private static PgRoom findRoom(PgRoom[] rooms, int roomNo) {
        for (int i = 0; i < rooms.length; i++) {
            if (rooms[i].roomNo == roomNo) {
                return rooms[i];
            }
        }
        throw new IllegalArgumentException("Room " + roomNo + " does not exist");
    }

    public static void main(String[] args) {
        // Task 1: Allot 3 beds in a room of capacity 2 using a loop and try-catch
        System.out.println("=== Task 1: Room Capacity 2 / 3 Attempts ===");
        PgRoom testRoom = new PgRoom(100, 2, 0);
        for (int i = 1; i <= 3; i++) {
            try {
                testRoom.allotBed();
                System.out.println("Attempt " + i + ": Bed allotted in Room " + testRoom.roomNo +
                                   " (" + testRoom.occupied + "/" + testRoom.capacity + ")");
            } catch (IllegalStateException e) {
                System.out.println("Attempt " + i + " failed: " + e.getMessage());
            }
        }

        // Task 2: 6 raw applications ("roomNo:age") with 2 non-numeric entries
        System.out.println("\n=== Task 2: Parsing Raw Applications ===");
        String[] rawEntries = {
            "101:21",
            "abc:19",
            "102:23",
            "102:two",
            "101:25",
            "101:18"
        };

        int[] validRooms = new int[rawEntries.length];
        int[] validAges = new int[rawEntries.length];
        boolean[] isValidNumber = new boolean[rawEntries.length];

        for (int i = 0; i < rawEntries.length; i++) {
            String entry = rawEntries[i];
            try {
                String[] parts = entry.split(":");
                if (parts.length != 2) {
                    throw new NumberFormatException("Expected roomNo:age");
                }
                int rNo = Integer.parseInt(parts[0].trim());
                int ageVal = Integer.parseInt(parts[1].trim());
                validRooms[i] = rNo;
                validAges[i] = ageVal;
                isValidNumber[i] = true;
                System.out.println("Parsed -> Room: " + rNo + ", Age: " + ageVal);
            } catch (NumberFormatException e) {
                isValidNumber[i] = false;
                System.out.println("Skipped bad entry: " + entry);
            }
        }

        // Task 3: Call validateAge for every entry with valid numbers, plus test 16, 21, 61
        System.out.println("\n=== Task 3: Age Validation ===");
        for (int i = 0; i < rawEntries.length; i++) {
            if (isValidNumber[i]) {
                try {
                    validateAge(validAges[i]);
                    System.out.println("Entry \"" + rawEntries[i] + "\" -> Age " + validAges[i] + " is valid.");
                } catch (Exception e) {
                    System.out.println("Entry \"" + rawEntries[i] + "\" -> " + e.getMessage());
                }
            }
        }

        int[] sampleAges = {16, 21, 61};
        for (int i = 0; i < sampleAges.length; i++) {
            try {
                validateAge(sampleAges[i]);
                System.out.println("Sample age " + sampleAges[i] + " -> Valid");
            } catch (Exception e) {
                System.out.println("Sample age " + sampleAges[i] + " -> " + e.getMessage());
            }
        }

        // Task 4: Room 101 (capacity 2) and Room 102 (capacity 1) with 7 applications
        System.out.println("\n=== Task 4: Processing 7 Applications ===");
        PgRoom[] rooms = {
            new PgRoom(101, 2, 0),
            new PgRoom(102, 1, 0)
        };

        String[] applications = {
            "101:20",     // 1. Allotted in Room 101 (1/2)
            "102:22",     // 2. Allotted in Room 102 (1/1)
            "102:24",     // 3. Room 102 full
            "101:16",     // 4. Bad age (16)
            "x10:21",     // 5. Bad number
            "101:26",     // 6. Allotted in Room 101 (2/2)
            "101:19"      // 7. Room 101 full
        };

        int allottedCount = 0;
        int rejectedCount = 0;

        for (int i = 0; i < applications.length; i++) {
            int appNum = i + 1;
            String app = applications[i];
            try {
                String[] parts = app.split(":");
                if (parts.length != 2) {
                    throw new NumberFormatException("Invalid format: " + app);
                }
                int roomNo = Integer.parseInt(parts[0].trim());
                int age = Integer.parseInt(parts[1].trim());

                validateAge(age);
                PgRoom room = findRoom(rooms, roomNo);
                room.allotBed();

                allottedCount++;
                System.out.println("App " + appNum + " (" + app + "): Allotted in Room " +
                                   room.roomNo + " [" + room.occupied + "/" + room.capacity + "]");
            } catch (Exception e) {
                rejectedCount++;
                System.out.println("App " + appNum + " (" + app + "): Rejected - " + e.getMessage());
            } finally {
                System.out.println("Application " + appNum + " processed");
            }
        }

        System.out.println("\n=== Totals ===");
        System.out.println("Allotted: " + allottedCount);
        System.out.println("Rejected: " + rejectedCount);
    }
}

/*
 * --- CONSOLE OUTPUT ---
 *
 * === Task 1: Room Capacity 2 / 3 Attempts ===
 * Attempt 1: Bed allotted in Room 100 (1/2)
 * Attempt 2: Bed allotted in Room 100 (2/2)
 * Attempt 3 failed: Room 100 is full
 *
 * === Task 2: Parsing Raw Applications ===
 * Parsed -> Room: 101, Age: 21
 * Skipped bad entry: abc:19
 * Parsed -> Room: 102, Age: 23
 * Skipped bad entry: 102:two
 * Parsed -> Room: 101, Age: 25
 * Parsed -> Room: 101, Age: 18
 *
 * === Task 3: Age Validation ===
 * Entry "101:21" -> Age 21 is valid.
 * Entry "102:23" -> Age 23 is valid.
 * Entry "101:25" -> Age 25 is valid.
 * Entry "101:18" -> Age 18 is valid.
 * Sample age 16 -> Age must be 17 to 60
 * Sample age 21 -> Valid
 * Sample age 61 -> Age must be 17 to 60
 *
 * === Task 4: Processing 7 Applications ===
 * App 1 (101:20): Allotted in Room 101 [1/2]
 * Application 1 processed
 * App 2 (102:22): Allotted in Room 102 [1/1]
 * Application 2 processed
 * App 3 (102:24): Rejected - Room 102 is full
 * Application 3 processed
 * App 4 (101:16): Rejected - Age must be 17 to 60
 * Application 4 processed
 * App 5 (x10:21): Rejected - For input string: "x10"
 * Application 5 processed
 * App 6 (101:26): Allotted in Room 101 [2/2]
 * Application 6 processed
 * App 7 (101:19): Rejected - Room 101 is full
 * Application 7 processed
 *
 * === Totals ==
 * Allotted: 3
 * Rejected: 4
 */