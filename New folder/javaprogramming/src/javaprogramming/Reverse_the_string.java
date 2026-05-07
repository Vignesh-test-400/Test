package javaprogramming;

import java.util.Scanner;

public class Reverse_the_string {

	public static void main(String[] args) {
        String original = "Java Programming";
        String reversed = "";
        
        // Start from the last index and move to 0
        for (int i = original.length() - 1; i >= 0; i--) {
            reversed += original.charAt(i);
        }
        
        System.out.println("Reversed: " + reversed);
    }
}
		
