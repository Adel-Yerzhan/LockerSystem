public class Locker {
    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("Error: locker number must be >= 1");
        }
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("Error: a locker size must be 1-100");
        }
        this.number = number;
        this.size = size;
        this.owner = null;
    }

    public int getNumber() { return number; }
    public int getSize() { return size; }
    public Student getOwner() { return owner; }

    public boolean isFree() {
        return owner == null;
    }

    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }

    public void put(Student student) {
        if (student == null) return;
        if (isFree() && student.getBagSize() <= size) {
            this.owner = student;
        }
    }

    public void take() {
        this.owner = null;
    }
}