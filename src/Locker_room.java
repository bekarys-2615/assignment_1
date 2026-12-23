public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 0) {
            capacity = 0;
        }
        lockers = new Locker[capacity];
        count = 0;
    }

    public boolean addLocker(int size) {
        if (count == lockers.length || !Locker.isSizeValid(size)) {
            return false;
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
        return true;
    }

    public Locker put(Student student) {
        if (student == null || student.getBagSize() == 0) {
            return null;
        }
        if (getLockerOf(student.getName()) != null) {
            return null;
        }
        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            if (locker.isFree() && locker.getSize() >= student.getBagSize()) {
                // strict "<": if sizes are equal, the smaller number stays
                if (best == null || locker.getSize() < best.getSize()) {
                    best = locker;
                }
            }
        }
        if (best != null) {
            best.put(student);
        }
        return best;
    }

    public Locker take(String name) {
        Locker locker = getLockerOf(name);
        if (locker != null) {
            locker.take();
        }
        return locker;
    }

    public Locker getLockerOf(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) {
                return lockers[i];
            }
        }
        return null;
    }

    public int countOccupied() {
        int result = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                result++;
            }
        }
        return result;
    }

    public int getFreeVolume() {
        int sum = 0;
        for (int i = 0; i < count; i++) {
            if (lockers[i].isFree()) {
                sum += lockers[i].getSize();
            }
        }
        return sum;
    }

    public int getOccupiedVolume() {
        int sum = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                sum += lockers[i].getSize();
            }
        }
        return sum;
    }

    public int getBagsVolume() {
        int sum = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                sum += lockers[i].getOwner().getBagSize();
            }
        }
        return sum;
    }

    public int getEmptyVolume() {
        return getOccupiedVolume() - getBagsVolume();
    }

    public int getCount() {
        return count;
    }

    public String getStatus() {
        String text = "";
        for (int i = 0; i < count; i++) {
            text = text + lockers[i].toString();
            if (i < count - 1) {
                text = text + "\n";
            }
        }
        return text;
    }

    public String getReport() {
        String text = "";
        for (int i = 0; i < count; i++) {
            text = text + lockers[i].toReportString() + "\n";
        }
        text = text + "Occupied lockers: " + countOccupied() + " of " + count + "\n";
        text = text + "Free volume: " + getFreeVolume() + " l\n";
        text = text + "Occupied volume: " + getOccupiedVolume() + " l (bags "
                + getBagsVolume() + " l, empty " + getEmptyVolume() + " l)";
        return text;
    }
}
