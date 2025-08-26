package lesson1;

public class main4 {

        public static void main(String[] args) {
            IronSuit suit = new IronSuit("Mark 42", 1.0, 2.0, 1.5, 150.0, 1, "STARK01", 90);

            // Test thường
            suit.fly("Hanoi", "Da Nang", 800);

            // Test có progress bar
            suit.flyWithProgress("Hanoi", "Da Nang", 20);
        }
    }

