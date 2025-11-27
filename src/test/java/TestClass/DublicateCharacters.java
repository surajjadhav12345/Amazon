package TestClass;

import java.util.HashMap;

public class DublicateCharacters {
	public static void main(String[] args) {

        String str = "automation testing";
        str = str.replace(" ", "").toLowerCase();  // remove spaces

        int[] freq = new int[256];   // for all ASCII characters

        // Count occurrences of each character
        for (char ch : str.toCharArray()) {
            freq[ch]++;
        }

        // Print duplicates
        System.out.println("Duplicate characters are:");
        for (int i = 0; i < 256; i++) {
            if (freq[i] > 1) {
                System.out.println((char)i + " → " + freq[i] + " times");
            }
        }
    }
}
