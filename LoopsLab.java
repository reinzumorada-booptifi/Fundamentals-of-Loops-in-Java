/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package loopslab;

import java.util.Scanner;

/**
 *
 * @author MORADA_CPE112
 */
public class LoopsLab {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n======== MENU ========");
            System.out.println("1. Multiplication Table");
            System.out.println("2. Sum of Numbers");
            System.out.println("3. Factorial");
            System.out.println("4. Even and Odd Numbers");
            System.out.println("5. Reverse a Number");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter a number: ");
                    int number = input.nextInt();
                    for (int i = 1; i <= 10; i++) {
                        System.out.println(number + " x " + i + " = " + (number * i));
                    }
                    break;

                case 2:
                    System.out.print("Enter a number: ");
                    int n = input.nextInt();
                    int sum = 0;
                    int i = 1;
                    while (i <= n) {
                        sum += i;
                        i++;
                    }
                    System.out.println("Sum = " + sum);
                    break;

                case 3:
                    System.out.print("Enter a number: ");
                    n = input.nextInt();
                    int factorial = 1;
                    do {
                        factorial *= n;
                        n--;
                    } while (1 <= n);
                    System.out.println("Factorial = " + factorial);
                    break;

                case 4:
                    System.out.print("Enter a number: ");
                    n = input.nextInt();
                    System.out.print("Even numbers: ");
                    for (i = 1; i <= n; i++) {
                        if (i % 2 == 0) {
                            System.out.print(i + " ");
                        }
                    }
                    System.out.println();
                    System.out.print("Odd numbers: ");
                    for (i = 1; i <= n; i++) {
                        if (i % 2 != 0) {
                            System.out.print(i + " ");
                        }
                    }
                    System.out.println();
                    break;

                case 5:
                    System.out.print("Enter a number: ");
                    number = input.nextInt();
                    int reversed = 0;
                    while (number != 0) {
                        int digit = number % 10;
                        reversed = reversed * 10 + digit;
                        number /= 10;
                    }
                    System.out.println("Reversed: " + reversed);
                    break;

                case 0:
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice, please try again.");
            }
        } while (choice != 0);

        input.close();
    }
}
