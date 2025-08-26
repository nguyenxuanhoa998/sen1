    package lesson1;

    public class Car extends Vehicle {

        private String owner;

        private static final double WEIGHT_MIN = 1000.0;
        private static final double WEIGHT_MAX = 2000.0;
        private static final double LENGTH_MIN = 1.5;
        private static final double LENGTH_MAX = 3.5;
        private static final int REGISTRATION_MAX_LENGTH = 6;

        // Constructor
        public Car(String name, double width, double height, double length, double weight,
                   int seatingCapacity, String owner, String registrationNumber) {
            super(name, width, height, length, weight, seatingCapacity, registrationNumber);

            if (!isValidWeight(weight)) {
                throw new IllegalArgumentException("Car weight must be between "
                        + WEIGHT_MIN + " and " + WEIGHT_MAX + " kgs");
            }
            if (!isValidLength(length)) {
                throw new IllegalArgumentException("Car length must be between "
                        + LENGTH_MIN + " and " + LENGTH_MAX + " meters");
            }

            this.owner = owner;
        }

        // ===== Validation Methods =====
        public boolean isValidWeight(double weight) {
            return weight >= WEIGHT_MIN && weight <= WEIGHT_MAX;
        }

        public boolean isValidLength(double length) {
            return length >= LENGTH_MIN && length <= LENGTH_MAX;
        }

        public boolean isValidRegistrationNumber(String registrationNumber) {
            return registrationNumber != null
                    && !registrationNumber.trim().isEmpty()
                    && registrationNumber.length() <= REGISTRATION_MAX_LENGTH;
        }

        // ===== Setters (with validation) =====
        @Override
        public void setWeight(double weight) {
            if (!isValidWeight(weight)) {
                throw new IllegalArgumentException("Wrong weight input: must be between "
                        + WEIGHT_MIN + " and " + WEIGHT_MAX);
            }
            super.setWeight(weight);
        }

        @Override
        public void setLength(double length) {
            if (!isValidLength(length)) {
                throw new IllegalArgumentException("Wrong length input: must be between "
                        + LENGTH_MIN + " and " + LENGTH_MAX);
            }
            super.setLength(length);
        }

        @Override
        public void setRegistrationNumber(String registrationNumber) {
            if (!isValidRegistrationNumber(registrationNumber)) {
                throw new IllegalArgumentException("Invalid registration number!");
            }
            super.setRegistrationNumber(registrationNumber);
        }

        // ===== Getter =====
        public String getOwner() {
            return owner;
        }
    }
