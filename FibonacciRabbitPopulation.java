/*
 * Lab 2 - Task 2
 * Rabbit population calculation using Fibonacci sequence.
 */
public class Lab2Task2 {

    public static void main(String[] args) {
        int months = 24;

        // Base cases: month 1 and 2 start with 1 pair
        long f1 = 1;
        long f2 = 1;

        // Iterate to find the 24th month
        for (int m = 3; m <= months; m++) {
            long temp = f1 + f2;
            f1 = f2;
            f2 = temp;
        }

        // The question asks for the mathematician who defined this problem
        String mathematician = "Fibonacci (Leonardo of Pisa)";

        System.out.println("Mathematician: " + mathematician);
        System.out.println("Total rabbit pairs at month " + months + ": " + f2);
    }
}