/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
        int r = (int)(Math.random() * 255);
        int g = (int)(Math.random() * 255);
        int b = (int)(Math.random() * 255); 
        System.out.println("1. Random color");
        getColor(r, g, b);

        int compR = 255 - r;
        int compG = 255 - g;
        int compB = 255 - b;

        System.out.println("2. complementary");
        getColor (compR, compG, compB);

        System.out.println("3. Triadic Colors");
        getColor(r, g, b);
        getColor(b, r, g);
        getColor(g, b, r);

        int darkR = (int)(Math.random() * 129);
        int darkG = (int)(Math.random() * 129);
        int darkB = (int)(Math.random() * 129);
        System.out.println("4.Dark Color");
        getColor(darkR, darkG, darkB );

        int lightR = (int)(Math.random() * 128) + 128;
        int lightG = (int)(Math.random() * 128) + 128;
        int lightB = (int)(Math.random() * 128) + 128;
        System.out.println("5.Light Color");
        getColor(lightR, lightG, lightB );

        int bluerR = (int)(Math.random() * 129);
        int bluerG = (int)(Math.random() * 129);
        int bluerB = (int)(Math.random() * 128) + 128;
        System.out.println("6.Bluer Color");
        getColor(bluerR, bluerG, bluerB );
     
        System.out.println("7. Custom Color");
        getColor(10, 20, 30);
		// Call getColor(#, #, #);
	}

	public static void getColor(int red, int green, int blue){
        String startColor = "\u001B[48;2;" + red + ";" + green + ";" + blue + "m";
        String resetColor = "\u001B[0m";
        String swatch = startColor + "                    " + resetColor;
        System.out.println(swatch);
    }
}
