
public class FibonacciRabbitPopulation {

    public static void main(String[] args) {
        int months = 24;

       
        long f1 = 1;
        long f2 = 1;

        
        for (int m = 3; m <= months; m++) {
            long temp = f1 + f2;
            f1 = f2;
            f2 = temp;
        }

        
        String mathematician = "Fibonacci (Leonardo of Pisa)";

        System.out.println("Mathematician: " + mathematician);
        System.out.println("Total rabbit pairs at month " + months + ": " + f2);
    }
}
