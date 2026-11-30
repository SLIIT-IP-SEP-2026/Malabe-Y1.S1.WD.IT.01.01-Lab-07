import java.util.Scanner;

public class IT26102461Lab7Q3 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        for (int i = 1; i <= 5; i++) {

            System.out.println("Customer " + i);

            System.out.print("Enter total bill amount: ");
            double bill = input.nextDouble();

            System.out.print("Enter mode of payment (C for cash, O for other): ");
            String mode = input.next();

            double discount = 0;
            double amount;

            if (mode.equalsIgnoreCase("C")) {

                discount = bill * 5 / 100;
                amount = bill - discount;

                System.out.println("Discount is: " + discount);
                System.out.println("Amount to be paid: " + amount);

            } else if (mode.equalsIgnoreCase("O")) {

                amount = bill;

                System.out.println("Discount is: " + discount);
                System.out.println("Amount to be paid: " + amount);

            } else {

                System.out.println("Payment Mode is Not Valid");
            }

            System.out.println();
        }

        input.close();
    }
}