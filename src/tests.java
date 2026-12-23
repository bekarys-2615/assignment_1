public class Tests {
    private static int total = 0;
    private static int passed = 0;

    public static void main(String[] args) {
        LockerRoom room = Main.buildRoom("6", "10 20 20 30 50 80");

        test(room, "put Aliya 15", "Aliya -> locker 2 (20 l)");
        test(room, "put Dias 25", "Dias -> locker 4 (30 l)");
        test(room, "put Erlan 18", "Erlan -> locker 3 (20 l)");
        test(room, "put Anna 10", "Anna -> locker 1 (10 l)");
        test(room, "put Timur 90", "Error: no free locker for Timur");
        test(room, "put Max 120", "Error: a bag must have 1-100 l");
        test(room, "put Max 0", "Error: a bag must have 1-100 l");
        test(room, "put Max abc", "Error: a bag size must be a number");
        test(room, "put Aliya 5", "Error: Aliya already has a locker");
        test(room, "where Dias", "Dias: locker 4");
        test(room, "where Bob", "Error: Bob has no locker");
        test(room, "take Bob", "Error: Bob has no locker");
        test(room, "take Aliya", "Aliya took the bag from locker 2");
        test(room, "put Aliya 15", "Aliya -> locker 2 (20 l)");
        test(room, "put Big 80", "Big -> locker 6 (80 l)");
        test(room, "put Huge 100", "Error: no free locker for Huge");
        test(room, "hello", "Error: unknown command or wrong arguments");
        test(room, "report", "Occupied volume: 160 l (bags 148 l, empty 12 l)");

        check("3 lockers: 10 0 30", "Error: a locker size must be 1-100", Main.getRoomError("3", "10 0 30"));
        check("barcode 230789", "Occupied volume: 180 l (bags 115 l, empty 65 l)", Main.barcodeDay("230789"));

        System.out.println("Passed " + passed + " of " + total);
    }

    private static void test(LockerRoom room, String input, String expected) {
        check(input, expected, Main.execute(room, input));
    }

    private static void check(String input, String expected, String actual) {
        actual = lastLine(actual);
        total++;
        String result = "FAIL";
        if (expected.equals(actual)) {
            result = "PASS";
            passed++;
        }
        System.out.println("Test " + total + ": input: " + input + "; expected: " + expected
                + "; actual: " + actual + "; result: " + result);
    }

    private static String lastLine(String text) {
        text = text.trim();
        int position = text.lastIndexOf("\n");
        return text.substring(position + 1);
    }
}
