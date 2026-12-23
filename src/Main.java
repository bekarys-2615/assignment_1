import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextLine()) {
            return;
        }
        String first = scanner.nextLine().trim();

        if (first.startsWith("barcode ")) {
            System.out.print(barcodeDay(first.substring(8).trim()));
            return;
        }

        String sizes = "";
        if (scanner.hasNextLine()) {
            sizes = scanner.nextLine();
        }
        String error = getRoomError(first, sizes);
        if (!error.equals("")) {
            System.out.println(error);
            return;
        }

        LockerRoom room = buildRoom(first, sizes);
        System.out.println(room.getStatus());

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (!line.equals("")) {
                System.out.println(execute(room, line));
            }
        }
    }

    public static boolean isNumber(String text) {
        int start = 0;
        if (text.startsWith("-")) {
            start = 1;
        }
        if (text.length() == start || text.length() - start > 9) {
            return false;
        }
        for (int i = start; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }

    public static String getRoomError(String countText, String sizesText) {
        countText = countText.trim();
        if (!isNumber(countText)) {
            return "Error: the number of lockers must be 1-1000";
        }
        int n = Integer.parseInt(countText);
        if (n < 1 || n > 1000) {
            return "Error: the number of lockers must be 1-1000";
        }
        String[] parts = sizesText.trim().split("\\s+");
        if (parts.length != n) {
            return "Error: expected " + n + " locker sizes";
        }
        for (int i = 0; i < n; i++) {
            if (!isNumber(parts[i])) {
                return "Error: a locker size must be a number";
            }
            if (!Locker.isSizeValid(Integer.parseInt(parts[i]))) {
                return "Error: a locker size must be 1-100";
            }
        }
        return "";
    }

    public static LockerRoom buildRoom(String countText, String sizesText) {
        int n = Integer.parseInt(countText.trim());
        LockerRoom room = new LockerRoom(n);
        String[] parts = sizesText.trim().split("\\s+");
        for (int i = 0; i < n; i++) {
            room.addLocker(Integer.parseInt(parts[i]));
        }
        return room;
    }

    public static String execute(LockerRoom room, String line) {
        String[] words = line.trim().split("\\s+");

        if (words[0].equals("put") && words.length == 3) {
            if (!isNumber(words[2])) {
                return "Error: a bag size must be a number";
            }
            int size = Integer.parseInt(words[2]);
            if (!Student.isBagSizeValid(size)) {
                return "Error: a bag must have 1-100 l";
            }
            Student student = new Student(words[1], size);
            Locker locker = room.put(student);
            if (locker == null) {
                if (room.getLockerOf(words[1]) != null) {
                    return "Error: " + words[1] + " already has a locker";
                }
                return "Error: no free locker for " + words[1];
            }
            return words[1] + " -> locker " + locker.getNumber() + " (" + locker.getSize() + " l)";
        }

        if (words[0].equals("take") && words.length == 2) {
            Locker locker = room.take(words[1]);
            if (locker == null) {
                return "Error: " + words[1] + " has no locker";
            }
            return words[1] + " took the bag from locker " + locker.getNumber();
        }

        if (words[0].equals("where") && words.length == 2) {
            Locker locker = room.getLockerOf(words[1]);
            if (locker == null) {
                return "Error: " + words[1] + " has no locker";
            }
            return words[1] + ": locker " + locker.getNumber();
        }

        if (words[0].equals("status") && words.length == 1) {
            return room.getStatus();
        }

        if (words[0].equals("report") && words.length == 1) {
            return room.getReport();
        }

        return "Error: unknown command or wrong arguments";
    }

    public static String barcodeDay(String barcode) {
        if (barcode.length() != 6 || barcode.startsWith("-") || !isNumber(barcode)) {
            return "Error: a barcode must have 6 digits\n";
        }
        LockerRoom room = buildRoom("6", "10 20 20 30 50 80");
        String text = "";
        for (int i = 0; i < 6; i++) {
            int bag = (barcode.charAt(i) - '0' + 1) * 5;
            text = text + execute(room, "put S" + (i + 1) + " " + bag) + "\n";
        }
        text = text + execute(room, "take S2") + "\n";
        text = text + execute(room, "take S5") + "\n";
        text = text + execute(room, "put S7 40") + "\n";
        text = text + execute(room, "put S8 15") + "\n";
        text = text + execute(room, "report") + "\n";
        return text;
    }
}
