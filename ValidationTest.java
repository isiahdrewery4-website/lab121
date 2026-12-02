public class ValidationTest {

    public static void main(String[] args) {

        String[] ids = {"User1", "User2", "User3"};
        int[] attempts = {2, 5, 1};

        System.out.println("Test 1: Valid data");
        System.out.println(
                LoginData.validData(ids, attempts));

        int[] negativeAttempts = {2, -1, 1};

        System.out.println("\nTest 2: Negative number");
        System.out.println(
                LoginData.validData(ids, negativeAttempts));

        String[] emptyIds = {};
        int[] emptyAttempts = {};

        System.out.println("\nTest 3: Empty arrays");
        System.out.println(
                LoginData.validData(emptyIds, emptyAttempts));

        String[] shortIds = {"User1", "User2"};
        int[] longAttempts = {2, 5, 1};

        System.out.println("\nTest 4: Different array lengths");
        System.out.println(
                LoginData.validData(shortIds, longAttempts));

        String[] missingId = {"User1", "", "User3"};

        System.out.println("\nTest 5: Empty account ID");
        System.out.println(
                LoginData.validData(missingId, attempts));

        System.out.println("\nTest 6: Null arrays");
        System.out.println(
                LoginData.validData(null, null));
    }
}
