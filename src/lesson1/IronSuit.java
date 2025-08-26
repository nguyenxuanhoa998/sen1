package lesson1;

public class IronSuit extends Vehicle {

    private int powerLevel; // thêm thuộc tính: năng lượng của bộ giáp (0–100)

    // Constructor
    public IronSuit(String name, double width, double height, double length,
                    double weight, int seatingCapacity, String registrationNumber,
                    int powerLevel) {
        super(name, width, height, length, weight, seatingCapacity, registrationNumber);

        if (powerLevel < 0 || powerLevel > 100) {
            throw new IllegalArgumentException("Power level must be 0–100");
        }
        this.powerLevel = powerLevel;
    }

    // Getter & Setter
    public int getPowerLevel() {
        return powerLevel;
    }

    public void setPowerLevel(int powerLevel) {
        if (powerLevel < 0 || powerLevel > 100) {
            throw new IllegalArgumentException("Power level must be 0–100");
        }
        this.powerLevel = powerLevel;
    }

    // Phương thức bay (Yêu cầu 1)
    public void fly(String from, String to, double distance) {
        System.out.println("Flying from " + from + " to " + to + ". Distance: " + distance + " km");
    }

    // Phương thức bay với progress bar (Yêu cầu 2)
    public void flyWithProgress(String from, String to, int distance) {
        System.out.print(from + " ");
        for (int i = 0; i < distance; i++) {
            try {
                Thread.sleep(300); // delay 0.3s
            } catch (InterruptedException e) {
                // ignore
            }
            System.out.print(".");
        }
        System.out.println(" " + to);
    }

    @Override
    public String toString() {
        return super.toString() + ", powerLevel=" + powerLevel + "%";
    }
}
