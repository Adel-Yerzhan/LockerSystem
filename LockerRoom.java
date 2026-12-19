public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            capacity = 1;
        }
        lockers = new Locker[capacity];
        count = 0;
    }

    public void addLocker(int size) {
        if (size < 1 || size > 100) {
            System.out.println("Error: a locker size must be 1-100");
            return;
        }
        if (count < lockers.length) {
            lockers[count] = new Locker(count + 1, size);
            count++;
        }
    }

    private int tabu(String aty) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                if (lockers[i].getOwner().getName().equals(aty)) {
                    return i;
                }
            }
        }
        return -1;
    }

    public void put(Student student) {
        if (student == null) return;
        if (student.getBagSize() < 1 || student.getBagSize() > 100) {
            System.out.println("Error: a bag must have 1-100 l");
            return;
        }
        if (tabu(student.getName()) != -1) {
            System.out.println("Error: " + student.getName() + " already has a locker");
            return;
        }
        Locker enKishi = null;
        for (int i = 0; i < count; i++) {
            if (lockers[i].isFree() && lockers[i].getSize() >= student.getBagSize()) {
                if (enKishi == null || lockers[i].getSize() < enKishi.getSize()) {
                    enKishi = lockers[i];
                }
            }
        }
        if (enKishi == null) {
            System.out.println("Error: no free locker for " + student.getName());
            return;
        }
        enKishi.put(student);
        System.out.println(student.getName() + " -> locker " + enKishi.getNumber() + " (" + enKishi.getSize() + " l)");
    }

    public void take(String name) {
        int index = tabu(name);
        if (index == -1) {
            System.out.println("Error: " + name + " has no locker");
            return;
        }
        lockers[index].take();
        System.out.println(name + " took the bag from locker " + lockers[index].getNumber());
    }

    public void where(String aty) {
        int index = tabu(aty);
        if (index == -1) {
            System.out.println("Error: " + aty + " has no locker");
            return;
        }
        System.out.println(aty + ": locker " + lockers[index].getNumber());
    }

    public void status() {
        for (int i = 0; i < count; i++) {
            if (lockers[i].isFree()) {
                System.out.println("Locker " + lockers[i].getNumber() + " (" + lockers[i].getSize() + " l): free");
            } else {
                System.out.println("Locker " + lockers[i].getNumber() + " (" + lockers[i].getSize() + " l): "
                        + lockers[i].getOwner().getName() + ", bag " + lockers[i].getOwner().getBagSize() + " l");
            }
        }
    }

    public void report() {
        int alinganSany = 0;
        int bosKolem = 0;
        int alinganKolem = 0;
        int sumkaKolem = 0;
        int artykKolem = 0;
        for (int i = 0; i < count; i++) {
            if (lockers[i].isFree()) {
                System.out.println("Locker " + lockers[i].getNumber() + " (" + lockers[i].getSize() + " l): free");
                bosKolem = bosKolem + lockers[i].getSize();
            } else {
                int bag = lockers[i].getOwner().getBagSize();
                int empty = lockers[i].getEmptySpace();
                System.out.println("Locker " + lockers[i].getNumber() + " (" + lockers[i].getSize() + " l): "
                        + lockers[i].getOwner().getName() + ", bag " + bag + " l, empty " + empty + " l");
                alinganSany++;
                alinganKolem = alinganKolem + lockers[i].getSize();
                sumkaKolem = sumkaKolem + bag;
                artykKolem = artykKolem + empty;
            }
        }
        System.out.println("Occupied lockers: " + alinganSany + " of " + count);
        System.out.println("Free volume: " + bosKolem + " l");
        System.out.println("Occupied volume: " + alinganKolem + " l (bags " + sumkaKolem + " l, empty " + artykKolem + " l)");
    }
}