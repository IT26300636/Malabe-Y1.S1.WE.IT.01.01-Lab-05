import java.util.Scanner;

public class IT26300636Lab5Q3 {
    public static final int MIN_DAY = 1;
    public static final int MAX_DAY = 31;
    public static final double DAILY_RATE = 48000.0;
    public static final double DISCOUNT_3_TO_4_DAYS = 0.10;
    public static final double DISCOUNT_5_OR_MORE_DAYS = 0.20;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Start Date (1-31): ");
        int startDate = input.nextInt();

        System.out.print("Enter End Date (1-31): ");
        int endDate = input.nextInt();

        // Validation 1: Days must be between 1 and 31
        if (startDate < MIN_DAY || startDate > MAX_DAY || endDate < MIN_DAY || endDate > MAX_DAY) {
            System.out.println("Error: Days must be between 1 and 31");
            input.close();
            return;
        }

        // Validation 2: Start date should be less than end date
        if (startDate >= endDate) {
            System.out.println("Error: Start Date must be less than End Date");
            input.close();
            return;
        }

        int daysReserved = endDate - startDate;
        double discountRate = 0.0;

        if (daysReserved >= 5) {
            discountRate = DISCOUNT_5_OR_MORE_DAYS;
        } else if (daysReserved >= 3) {
            discountRate = DISCOUNT_3_TO_4_DAYS;
        }

        double totalAmount = daysReserved * DAILY_RATE * (1.0 - discountRate);

        System.out.println("Room Charge Per Day: Rs. " + DAILY_RATE + "/=");
        System.out.println("Number of Days Reserved: " + daysReserved);
        System.out.println("Total Amount to be Paid: " + totalAmount);

        input.close();
    }
}