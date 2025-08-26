package lesson1;

public class Bus extends Vehicle {
    private int[] routes;   // ✅ mảng số tuyến

    private static final double WEIGHT_MIN = 5000.0;
    private static final double WEIGHT_MAX = 20000.0;
    private static final double LENGTH_MIN = 4.0;
    private static final double LENGTH_MAX = 10.0;
    private static final int REGISTRATION_MAX_LENGTH = 8;

    public Bus(String name, double width, double height, double length,
               double weight, int seatingCapacity, String registrationNumber, int[] routes) {

        super(name, width, height, length, weight, seatingCapacity, registrationNumber);

        if (!isValidWeight(weight)) {
            throw new IllegalArgumentException("Bus weight must be between " + WEIGHT_MIN + " and " + WEIGHT_MAX + " kgs");
        }
        if (!isValidLength(length)) {
            throw new IllegalArgumentException("Bus length must be between " + LENGTH_MIN + " and " + LENGTH_MAX + " meters");
        }
        if (!isValidRegistrationNumber(registrationNumber)) {
            throw new IllegalArgumentException("Bus registration number must be 1–" + REGISTRATION_MAX_LENGTH + " characters");
        }

        this.routes = routes;
    }

    public boolean isValidWeight(double weight) {
        return weight >= WEIGHT_MIN && weight <= WEIGHT_MAX;
    }

    @Override
    public void setWeight(double weight) {
        if (!isValidWeight(weight)) {
            throw new IllegalArgumentException("Wrong weight input: must be between "
                    + WEIGHT_MIN + " and " + WEIGHT_MAX);
        }
        super.setWeight(weight);
    }

    public boolean isValidLength(double length) {
        return length >= LENGTH_MIN && length <= LENGTH_MAX;
    }

    @Override
    public void setLength(double length) {
        if (!isValidLength(length)) {
            throw new IllegalArgumentException("Wrong length input: must be between "
                    + LENGTH_MIN + " and " + LENGTH_MAX);
        }
        super.setLength(length);
    }

    public boolean isValidRegistrationNumber(String registrationNumber) {
        return registrationNumber != null
                && !registrationNumber.trim().isEmpty()
                && registrationNumber.length() <= REGISTRATION_MAX_LENGTH;
    }

    @Override
    public void setRegistrationNumber(String registrationNumber) {
        if (!isValidRegistrationNumber(registrationNumber)) {
            throw new IllegalArgumentException("Invalid registration number!");
        }
        super.setRegistrationNumber(registrationNumber);
    }

    public int[] getRoutes() {
        return routes;
    }

    public void setRoutes(int[] routes) {
        this.routes = routes;
    }
}
