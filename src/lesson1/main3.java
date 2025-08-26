package lesson1;

public class main3 {

        public static void main(String[] args) {
           /* try {
                Vehicle v1 = new Vehicle("Toyota", 2.0, 1.5, 4.0, 1200, 5, "AB123");
                System.out.println("Vehicle hợp lệ: " + v1);
            } catch (IllegalArgumentException e) {
                System.out.println("Vehicle lỗi: " + e.getMessage());
            }

            try {
                Vehicle v2 = new Vehicle(" Honda ", -2.0, 1.5, 4.0, 1200, 5, "CD456");
                System.out.println("Vehicle hợp lệ: " + v2);
            } catch (IllegalArgumentException e) {
                System.out.println("Vehicle lỗi (width): " + e.getMessage());
            }

            try {
                Vehicle v3 = new Vehicle(" BMW ", 2.0, 1.5, 4.0, 1200, -5, "EF789");
                System.out.println(" Vehicle hợp lệ: " + v3);
            } catch (IllegalArgumentException e) {
                System.out.println("Vehicle lỗi (seatingCapacity): " + e.getMessage());
            }

            try {
                Vehicle v4 = new Vehicle("Audi", 2.0, 1.5, 4.0, 1200, 5, "   ");
                System.out.println("Vehicle hợp lệ: " + v4);
            } catch (IllegalArgumentException e) {
                System.out.println("Vehicle lỗi (registrationNumber): " + e.getMessage());
            }

            try {
                int[] routes = {1, 2, 3};
                Bus bus1 = new Bus("CityBus", 2.5, 3.0, 8.0, 10000, 40, "sdsfd", routes);
                System.out.println(" Bus hợp lệ: " + bus1);
            } catch (IllegalArgumentException e) {
                System.out.println(" Bus lỗi: " + e.getMessage());
            } */


            try {
                Car car1 = new Car("Mazda", 2.0, 1.4, 4.2, -500, 5, "CAR999", "Sedan");
                System.out.println("Car hợp lệ: " + car1);
            } catch (IllegalArgumentException e) {
                System.out.println("Car lỗi: " + e.getMessage());
            }
        }
    }




