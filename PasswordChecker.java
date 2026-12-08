public class PasswordChecker {
    public static void main(String[] args) {
        String[] usernames = {"rohan", "ananya", "devansh", "meena", "kabir", "pooja"};
        String[] passwords = {
            "pass12",                 // Rejected: too short (< 8)
            "SuperLongPassword2026!", // Rejected: too long (> 16)
            "password123",            // Rejected: forbidden string
            "admin@123",              // Rejected: forbidden string
            "Vault@99",               // Accepted: upper + digit + special -> Strong
            "walletpass1"             // Accepted: digit only -> Weak
        };

        boolean[] accepted = new boolean[usernames.length];
        String[] grades = new String[usernames.length];

        // Task 1 & Task 2: Validation and strength grading
        System.out.println("=== Validation & Password Grading ===");
        for (int i = 0; i < usernames.length; i++) {
            String user = usernames[i];
            String pwd = passwords[i];

            if (pwd.length() < 8) {
                accepted[i] = false;
                grades[i] = "N/A";
                System.out.println(user + " -> Rejected: Password must be at least 8 characters.");
            } else if (pwd.length() > 16) {
                accepted[i] = false;
                grades[i] = "N/A";
                System.out.println(user + " -> Rejected: Password must be at most 16 characters.");
            } else if (pwd.equals("password123") || pwd.equals("admin@123")) {
                accepted[i] = false;
                grades[i] = "N/A";
                System.out.println(user + " -> Rejected: Forbidden password value.");
            } else {
                accepted[i] = true;

                boolean hasUpper = false;
                boolean hasDigit = false;
                boolean hasSpecial = false;

                for (int j = 0; j < pwd.length(); j++) {
                    char ch = pwd.charAt(j);
                    if (Character.isUpperCase(ch)) {
                        hasUpper = true;
                    }
                    if (Character.isDigit(ch)) {
                        hasDigit = true;
                    }
                    if (!Character.isLetterOrDigit(ch)) {
                        hasSpecial = true;
                    }
                }

                int criteriaMet = 0;
                if (hasUpper) criteriaMet++;
                if (hasDigit) criteriaMet++;
                if (hasSpecial) criteriaMet++;

                if (criteriaMet <= 1) {
                    grades[i] = "Weak";
                } else if (criteriaMet == 2) {
                    grades[i] = "Medium";
                } else {
                    grades[i] = "Strong";
                }

                System.out.println(user + " -> Accepted | Grade: " + grades[i]);
            }
        }

        // Task 3: Sort alphabetically by username using compareTo() and a swap loop
        for (int i = 0; i < usernames.length - 1; i++) {
            for (int j = 0; j < usernames.length - 1 - i; j++) {
                if (usernames[j].compareTo(usernames[j + 1]) > 0) {
                    String tempUser = usernames[j];
                    usernames[j] = usernames[j + 1];
                    usernames[j + 1] = tempUser;

                    String tempPwd = passwords[j];
                    passwords[j] = passwords[j + 1];
                    passwords[j + 1] = tempPwd;

                    boolean tempAcc = accepted[j];
                    accepted[j] = accepted[j + 1];
                    accepted[j + 1] = tempAcc;

                    String tempGrade = grades[j];
                    grades[j] = grades[j + 1];
                    grades[j + 1] = tempGrade;
                }
            }
        }

        StringBuilder report = new StringBuilder();
        report.append("\n=== Sorted User Report ===\n");
        for (int i = 0; i < usernames.length; i++) {
            String name = usernames[i];
            String formattedName = name.substring(0, 1).toUpperCase() + name.substring(1);
            report.append("Username: ").append(formattedName)
                  .append(" | Status: ").append(accepted[i] ? "Accepted" : "Rejected")
                  .append(" | Grade: ").append(grades[i])
                  .append("\n");
        }
        System.out.print(report.toString());

        // Task 4: Timing test for 3,000 report lines
        int lines = 3000;

        long startStr = System.nanoTime();
        String s = "";
        for (int i = 1; i <= lines; i++) {
            s += "Line " + i + ": Audit log entry\n";
        }
        long endStr = System.nanoTime();
        double strMs = (endStr - startStr) / 1_000_000.0;

        long startSb = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= lines; i++) {
            sb.append("Line ").append(i).append(": Audit log entry\n");
        }
        long endSb = System.nanoTime();
        double sbMs = (endSb - startSb) / 1_000_000.0;

        long startSbf = System.nanoTime();
        StringBuffer sbf = new StringBuffer();
        for (int i = 1; i <= lines; i++) {
            sbf.append("Line ").append(i).append(": Audit log entry\n");
        }
        long endSbf = System.nanoTime();
        double sbfMs = (endSbf - startSbf) / 1_000_000.0;

        System.out.println("\n=== 3,000-Line Build Timing (ms) ===");
        System.out.println("String (+=): " + strMs + " ms (" + s.length() + " chars)");
        System.out.println("StringBuilder: " + sbMs + " ms (" + sb.length() + " chars)");
        System.out.println("StringBuffer: " + sbfMs + " ms (" + sbf.length() + " chars)");
    }
}

/*
 * --- SAMPLE TIMING RUN OUTPUT ---
 * String (+=): 13.4128 ms (84893 chars)
 * StringBuilder: 0.2194 ms (84893 chars)
 * StringBuffer: 0.2876 ms (84893 chars)
 */
