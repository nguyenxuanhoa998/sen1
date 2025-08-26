package lesson1;

public class Vehicle {
    private String name;
    private double width;
    private double height;
    private double length;
    private double weight;
    private int seatingCapacity;
    private String registrationNumber;

    private static final int MAX_NAME_LENGTH = 100;
    private static final int MIN_WIDTH = 0;
    private static final int MIN_HEIGHT = 0;
    private static final int MIN_LENGTH = 0;
    private static final int MIN_WEIGHT = 0;
    private static final int MIN_SEATING_CAPACITY = 0;
    private static final int MAX_REGISTRATION_LENGTH = 12;

    public Vehicle(String name, double width, double height, double length,
                   double weight, int seatingCapacity, String registrationNumber) {
        if (!isValidName(name)) {
            throw new IllegalArgumentException("Wrong format name input");
        }
        if (!isValidWidth(width)) {
            throw new IllegalArgumentException("Wrong format width input");
        }
        if (!isValidHeight(height)) {
            throw new IllegalArgumentException("Wrong format height input");
        }
        if (!isValidLength(length)) {
            throw new IllegalArgumentException("Wrong format length input");
        }
        if (!isValidWeight(weight)) {
            throw new IllegalArgumentException("Wrong weight format");
        }
        if (!isValidSeatingCapacity(seatingCapacity)) {
            throw new IllegalArgumentException("Wrong format seating capacity");
        }
        if (!isValidRegistrationNumber(registrationNumber)) {
            throw new IllegalArgumentException("Wrong format registration number");
        }

        this.name = name;
        this.width = width;
        this.height = height;
        this.length = length;
        this.weight = weight;
        this.seatingCapacity = seatingCapacity;
        this.registrationNumber = registrationNumber;
    }

    public boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty() && name.length() < MAX_NAME_LENGTH;
    }

    public boolean isValidWidth(double width) {
        return width > MIN_WIDTH;
    }

    public boolean isValidHeight(double height) {
        return height > MIN_HEIGHT;
    }

    public boolean isValidLength(double length) {
        return length > MIN_LENGTH;
    }

    public boolean isValidSeatingCapacity(int seatingCapacity) {
        return seatingCapacity > MIN_SEATING_CAPACITY;
    }

    public boolean isValidWeight(double weight) {
        return weight > MIN_WEIGHT;
    }

    public boolean isValidRegistrationNumber(String registrationNumber) {
        return registrationNumber != null
                && !registrationNumber.trim().isEmpty()
                && registrationNumber.length() < MAX_REGISTRATION_LENGTH;
    }

    // Getters
    public String getName() { return this.name; }
    public double getWidth() { return this.width; }
    public double getHeight() { return this.height; }
    public double getLength() { return this.length; }
    public double getWeight() { return this.weight; }
    public int getSeatingCapacity() { return this.seatingCapacity; }

    // Setters with validation
    public void setName(String name) {
        if (!isValidName(name)) {
            throw new IllegalArgumentException("Invalid name!");
        }
        this.name = name;
    }

    public void setLength(double length) {
        if (!isValidLength(length)) {
            throw new IllegalArgumentException("Invalid length!");
        }
        this.length = length;
    }

    public void setWidth(double width) {
        if (!isValidWidth(width)) {
            throw new IllegalArgumentException("Invalid width!");
        }
        this.width = width;
    }

    public void setWeight(double weight) {
        if (!isValidWeight(weight)) {
            throw new IllegalArgumentException("Invalid weight!");
        }
        this.weight = weight;
    }

    public void setSeatingCapacity(int seatingCapacity) {
        if (!isValidSeatingCapacity(seatingCapacity)) {
            throw new IllegalArgumentException("Invalid seating capacity!");
        }
        this.seatingCapacity = seatingCapacity;
    }

    public void setRegistrationNumber(String registrationNumber) {
        if (!isValidRegistrationNumber(registrationNumber)) {
            throw new IllegalArgumentException("Invalid registration number!");
        }
        this.registrationNumber = registrationNumber;
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " {" +
                "name='" + name + '\'' +
                ", width=" + width +
                ", height=" + height +
                ", length=" + length +
                ", weight=" + weight +
                ", seatingCapacity=" + seatingCapacity +
                ", registrationNumber='" + registrationNumber + '\'' +
                '}';
    }
}
