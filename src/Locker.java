public class Locker {
    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size) {
        if (number >= 1 && isSizeValid(size)) {
            this.number = number;
            this.size = size;
        }
    }

    public static boolean isSizeValid(int size) {
        return size >= 1 && size <= 100;
    }

    public boolean isFree() {
        return owner == null;
    }

    public boolean put(Student student) {
        if (student == null || !isFree() || student.getBagSize() > size) {
            return false;
        }
        owner = student;
        return true;
    }

    public Student take() {
        Student student = owner;
        owner = null;
        return student;
    }

    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }

    public String toString() {
        String text = "Locker " + number + " (" + size + " l): ";
        if (isFree()) {
            return text + "free";
        }
        return text + owner.getName() + ", bag " + owner.getBagSize() + " l";
    }

    public String toReportString() {
        if (isFree()) {
            return toString();
        }
        return toString() + ", empty " + getEmptySpace() + " l";
    }
}
