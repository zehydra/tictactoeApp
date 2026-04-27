package org.example;
import java.util.Scanner;

public class uc3 {
    public static int getUserInput() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a slot number (1-9): ");
        int slot = scanner.nextInt();

        return slot; // return the entered value
    }

    public static void main(String[] args) {

        int userSlot = getUserInput();  // method call

        System.out.println("You selected slot: " + userSlot);
    }
}
