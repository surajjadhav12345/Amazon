package TestClass;

import java.util.Scanner;

public class ElectricityBillCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter electricity units consumed: ");
        int units = scanner.nextInt();

        double billAmount = calculateBill(units);

        System.out.println("Total bill amount: ₹" + billAmount);
    }

    public static double calculateBill(int units) {
        double bill = 0;

        if (units <= 100) {
            bill = 0; // First 100 units are free
        } else if (units <= 200) {
            bill = (units - 100) * 1.0;
        } else if (units <= 400) {
            bill = (100 * 1.0) + (units - 200) * 1.5;
        } else if (units <= 600) {
            bill = (100 * 1.0) + (200 * 1.5) + (units - 400) * 2.0;
        } else {
            // If usage exceeds 600 units, you can define further slabs or show a message
            bill = (100 * 1.0) + (200 * 1.5) + (200 * 2.0);
            System.out.println("Usage exceeds 600 units. Additional charges may apply.");
        }

        return bill;
    }
}