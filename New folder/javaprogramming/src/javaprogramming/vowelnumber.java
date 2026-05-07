package javaprogramming;

public class vowelnumber {
	
	public static void main(String[] args) {
        String text = "Java Programming";
        String vowelsFound = "";
        String novowelsFound = ""; // Initialize as empty string, not null
        int count = 0;
        int counts = 0;

        String lowerText = text.toLowerCase();

        for (int i = 0; i < lowerText.length(); i++) {
            char ch = lowerText.charAt(i);

            // Check if the character is a letter (removes space count)
            if (Character.isLetter(ch)) {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    count++;
                    vowelsFound += text.charAt(i);
                } else {
                    counts++;
                    novowelsFound += text.charAt(i);
                }
            }
        }

        System.out.println("Vowels count: " + count);
        System.out.println("Extracted vowels: " + vowelsFound);
        System.out.println("Non-vowels count: " + counts);
        System.out.println("Extracted non-vowels: " + novowelsFound);
    }
	}


