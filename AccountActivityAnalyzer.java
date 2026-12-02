import java.util.Scanner;

public class AccountActivityAnalyzer {
    private static final int ACCOUNT_COUNT = 5;
    private static final int SUSPICIOUS_THRESHOLD = 5;

    static class ActivitySummary {
        long totalFailedAttempts;
        String highestAccountId;
        int highestFailedAttempts;
        double averageFailedAttempts;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            String[] accountIds = new String[ACCOUNT_COUNT];
            int[] failedAttempts = new int[ACCOUNT_COUNT];

            collectAccountData(input, accountIds, failedAttempts);
            displayAccountData(accountIds, failedAttempts);
            identifySuspiciousAccounts(accountIds, failedAttempts);

            ActivitySummary summary = calculateSummary(accountIds, failedAttempts);
            displaySummary(summary);
        }
    }

    public static void collectAccountData(Scanner input, String[] accountIds,
                                          int[] failedAttempts) {
        if (input == null || accountIds == null || failedAttempts == null
                || accountIds.length != failedAttempts.length) {
            throw new IllegalArgumentException("Account arrays must be valid and equal in length.");
        }

        for (int i = 0; i < accountIds.length; i++) {
            String id;
            do {
                System.out.print("Enter simulated account ID for record " + (i + 1) + ": ");
                id = input.nextLine().trim();
                if (id.isEmpty()) {
                    System.out.println("Invalid ID. Please enter a non-empty simulated ID.");
                }
            } while (id.isEmpty());
            accountIds[i] = id;

            failedAttempts[i] = readNonNegativeInteger(input,
                    "Enter failed login attempts for " + id + ": ");
        }
    }

    public static int readNonNegativeInteger(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();
            try {
                int attempts = Integer.parseInt(value);
                if (attempts >= 0) {
                    return attempts;
                }
                System.out.println("Invalid input. Enter a non-negative whole number.");
            } catch (NumberFormatException exception) {
                System.out.println("Invalid input. Enter a non-negative whole number.");
            }
        }
    }

    public static void displayAccountData(String[] accountIds, int[] failedAttempts) {
        if (!validArrays(accountIds, failedAttempts)) {
            System.out.println("Account data is invalid or contains no records.");
            return;
        }
        System.out.println("\n--- Account Login Records ---");
        for (int i = 0; i < accountIds.length; i++) {
            System.out.println(accountIds[i] + ": " + failedAttempts[i]
                    + " failed login attempt(s)");
        }
    }

    /** Flags records with at least five failed attempts and returns the count. */
    public static int identifySuspiciousAccounts(String[] accountIds,
                                                 int[] failedAttempts) {
        if (!validArrays(accountIds, failedAttempts)) {
            System.out.println("Cannot analyze invalid or empty account data.");
            return 0;
        }

        int flaggedCount = 0;
        System.out.println("\n--- Suspicious Account Activity (5 or more) ---");
        for (int i = 0; i < accountIds.length; i++) {
            if (failedAttempts[i] >= SUSPICIOUS_THRESHOLD) {
                System.out.println(accountIds[i] + " (" + failedAttempts[i] + " attempts)");
                flaggedCount++;
            }
        }
        if (flaggedCount == 0) {
            System.out.println("No suspicious account activity detected.");
        } else {
            System.out.println("Suspicious accounts detected: " + flaggedCount);
        }
        return flaggedCount;
    }

    public static ActivitySummary calculateSummary(String[] accountIds,
                                                   int[] failedAttempts) {
        if (!validArrays(accountIds, failedAttempts)) {
            return null;
        }

        ActivitySummary summary = new ActivitySummary();
        int highestIndex = 0;
        for (int i = 0; i < failedAttempts.length; i++) {
            summary.totalFailedAttempts += failedAttempts[i];
            if (failedAttempts[i] > failedAttempts[highestIndex]) {
                highestIndex = i;
            }
        }
        summary.highestAccountId = accountIds[highestIndex];
        summary.highestFailedAttempts = failedAttempts[highestIndex];
        summary.averageFailedAttempts = (double) summary.totalFailedAttempts
                / failedAttempts.length;
        return summary;
    }

    public static void displaySummary(ActivitySummary summary) {
        System.out.println("\n--- Account Activity Summary ---");
        if (summary == null) {
            System.out.println("Summary unavailable: invalid data or no records.");
            return;
        }
        System.out.println("Total failed login attempts: " + summary.totalFailedAttempts);
        System.out.println("Account with highest attempts: " + summary.highestAccountId
                + " (" + summary.highestFailedAttempts + ")");
        System.out.printf("Average failed attempts per account: %.2f%n",
                summary.averageFailedAttempts);
    }

    public static boolean validArrays(String[] accountIds, int[] failedAttempts) {
        if (accountIds == null || failedAttempts == null
                || accountIds.length == 0
                || accountIds.length != failedAttempts.length) {
            return false;
        }
        for (int i = 0; i < accountIds.length; i++) {
            if (accountIds[i] == null || accountIds[i].trim().isEmpty()
                    || failedAttempts[i] < 0) {
                return false;
            }
        }
        return true;
    }
}
