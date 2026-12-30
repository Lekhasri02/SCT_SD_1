
package sct.sd.task1;

import java.util.Scanner;

public class TemperatureConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("TEMPERATURE CONVERTER");
        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.println("3. Celsius to Kelvin");
        System.out.println("4. Kelvin to Celsius");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter temperature: ");
        double temp = sc.nextDouble();

        switch (choice) {
            case 1:
                System.out.println("Result: " + ((temp * 9 / 5) + 32) + " °F");
                break;

            case 2:
                System.out.println("Result: " + ((temp - 32) * 5 / 9) + " °C");
                break;

            case 3:
                System.out.println("Result: " + (temp + 273.15) + " K");
                break;

            case 4:
                System.out.println("Result: " + (temp - 273.15) + " °C");
                break;

            default:
                System.out.println("Invalid choice");
        }

        sc.close();
    }
}
