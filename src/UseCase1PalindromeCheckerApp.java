

public class UseCase1PalindromeCheckerApp {

    // Main Method - Entry point of the Java Application
    public static void main(String[] args) {

        // Hardcoded String Literal
        String word = "madam";

        System.out.println("======================================");
        System.out.println("        PalindromeChecker App         ");
        System.out.println("======================================");
        System.out.println("Hardcoded Word : " + word);

        // Reverse the string
        String reversed = "";
        for (int i = word.length() - 1; i >= 0; i--) {
            reversed = reversed + word.charAt(i);
        }

        // Check Palindrome using if-else
        if (word.equals(reversed)) {
            System.out.println("Result : \"" + word + "\" is a Palindrome.");
        } else {
            System.out.println("Result : \"" + word + "\" is NOT a Palindrome.");
        }

        System.out.println("======================================");
        System.out.println("Program executed successfully.");
    }
}


