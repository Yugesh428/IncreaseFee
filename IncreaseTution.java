public class IncreaseTution {

    public static void main(String[] args) {
        feeIncreaseTution();
    }

    public static void feeIncreaseTution() {

        System.out.println("The initial fee is RM1000");

        double fees = 1000;   
        double rate = 0.1;     

        for (int year = 1; year <= 10; year++) {
            double increase = fees * rate;  
            fees = fees + increase;

            System.out.println("Year " + year + " Fee: RM " + fees);
        }
    }
}
