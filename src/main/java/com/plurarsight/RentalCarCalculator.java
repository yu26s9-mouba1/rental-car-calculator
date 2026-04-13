package com.plurarsight;
import java.util.Scanner;
public class RentalCarCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please, enter date:");
        String pickupDate = scanner.nextLine();

        System.out.print("Enter number of rental days: ");
        int rentalDays = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Do you want an electronic toll tag for $3.95/day? (yes/no): ");
        String tollTagAnswer = scanner.nextLine();

        System.out.print("Do you want a GPS for $2.95/day? (yes/no): ");
        String gpsAnswer = scanner.nextLine();

        System.out.print("Do you want roadside assistance for $3.95/day? (yes/no): ");
        String roadsideAnswer = scanner.nextLine();

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        double dailyRentalRate = 29.99;
        double tollTagRate = 3.95;
        double gpsRate = 2.95;
        double roadsideRate = 3.95;


        double basicRentalCost = dailyRentalRate * rentalDays;


        double optionsCost = 0.0;

        if (tollTagAnswer.equalsIgnoreCase("yes")) {
            optionsCost += tollTagRate * rentalDays;
        }

        if (gpsAnswer.equalsIgnoreCase("yes")) {
            optionsCost += gpsRate * rentalDays;
        }

        if (roadsideAnswer.equalsIgnoreCase("yes")) {
            optionsCost += roadsideRate * rentalDays;
        }

        double underageSurcharge = 0.0;

        if (age < 25) {
            underageSurcharge = basicRentalCost * 0.30;
        }


        double totalCost = basicRentalCost + optionsCost + underageSurcharge;

        System.out.println();
        System.out.println("Rental Car Estimate");
        System.out.println("-------------------");
        System.out.println("Pickup date: " + pickupDate);
        System.out.printf("Basic car rental: $%.2f%n", basicRentalCost);
        System.out.printf("Options cost: $%.2f%n", optionsCost);
        System.out.printf("Underage driver surcharge: $%.2f%n", underageSurcharge);
        System.out.printf("Total cost: $%.2f%n", totalCost);





    }
}
