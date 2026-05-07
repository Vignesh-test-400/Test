package javaprogramming;

import java.util.LinkedHashSet;
import java.util.Set;

public class uniquevowels {

	public static void main(String[] args) {
	    String text = "Java Programming";
	    Set<Character> uniqueVowels = new LinkedHashSet<>();
	    Set<Character> nouniqueVowels = new LinkedHashSet<>();
	    
	    String lowerText = text.toLowerCase();

	    for (int i = 0; i < lowerText.length(); i++) {
	        char ch = lowerText.charAt(i);
	        
	        // 1. Check if the character is actually a letter (removes spaces/punctuation)
	        if (Character.isLetter(ch)) {
	            // 2. Check if it's a vowel
	            if ("aeiou".indexOf(ch) != -1) {
	                uniqueVowels.add(ch);
	            } else {
	                nouniqueVowels.add(ch);
	            }
	        }
	    }

	    System.out.println("Unique Vowels: " + uniqueVowels);
	    System.out.println("Unique Vowel Count: " + uniqueVowels.size());
	    System.out.println("Unique Non-Vowels: " + nouniqueVowels);
	    System.out.println("Unique Non-Vowel Count: " + nouniqueVowels.size());
	}
}

