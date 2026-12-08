/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;

public class starter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Ascii Museum!");
        System.out.println("Please select what exhibit you'd like to view.");
        System.out.println("1. Animals");
        System.out.println("2. Space");
        System.out.println("3. Food");

        String exhibit = scanner.nextLine().trim().toLowerCase();

        if (exhibit.equals("2") || exhibit.equals("space")) {
            System.out.println();
            System.out.println("--- Space Wing ---");
            System.out.println("1. Rocket");
            System.out.println("2. Moon");
            System.out.print("Which piece? ");

            String piece = scanner.nextLine().trim().toLowerCase();

            if (piece.equals("1") || piece.equals("rocket")) {
                System.out.println();
                System.out.println("  /\\");
                System.out.println(" /  \\");
                System.out.println(" |  |");
                System.out.println(" |O |");
                System.out.println(" |  |");
                System.out.println("/|  |\\");
                System.out.println("/ |  | \\");
                System.out.println("  ^^^^^^");
                System.out.println("\"Liftoff\"");
                System.out.println();
            } else if (piece.equals("2") || piece.equals("moon")) {
                System.out.println("\n  _.._\n.'    '.\n|  . .  |\n'.    .'\n  `''`\n");
            } else {
                System.out.println("\nPiece not found.");
            }
        } else if (exhibit.equals("1") || exhibit.equals("animals")) {
            System.out.println("\n--- Animals Wing ---");
        } else if (exhibit.equals("3") || exhibit.equals("food")) {
            System.out.println("\n--- Food Wing ---");
        } else {
            System.out.println("\nExhibit not found.");
        }

        System.out.println("Thanks for visiting the Ascii Museum!");
        scanner.close();
    }
}