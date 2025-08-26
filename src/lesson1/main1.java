package lesson1;

public class main1 {
    public static void main(String[] args) {
        MaxMinList a = new MaxMinList();

        a.add(3);
        a.add(5);
        a.add(7);

        System.out.println(a.min());
    }
}
