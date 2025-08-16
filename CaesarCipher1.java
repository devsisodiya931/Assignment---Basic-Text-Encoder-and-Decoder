import java.util.Scanner;

public class CaesarCipher1 {

    // Method to encode a message
    public static String encode(String message, int shift) {
        StringBuilder encoded = new StringBuilder();

        for (char ch : message.toCharArray()) {
            if (Character.isUpperCase(ch)) {
                // Shift within 'A' - 'Z'
                char shifted = (char) ((ch - 'A' + shift) % 26 + 'A');
                encoded.append(shifted);
            } else if (Character.isLowerCase(ch)) {
                // Shift within 'a' - 'z'
                char shifted = (char) ((ch - 'a' + shift) % 26 + 'a');
                encoded.append(shifted);
            } else {
                // Keep non-alphabetic characters unchanged
                encoded.append(ch);
            }
        }
        return encoded.toString();
    }

    // Method to decode a message
    public static String decode(String message, int shift) {
        // Decoding is just encoding with negative shift
        return encode(message, 26 - (shift % 26));
    }

    // Display menu
    public static void displayMenu() {
        System.out.println("\n===== Text Encoder & Decoder =====");
        System.out.println("1. Encode a message");
        System.out.println("2. Decode a message");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            displayMenu();
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1: // Encode
                    System.out.print("Enter the message to encode: ");
                    String messageToEncode = sc.nextLine();
                    System.out.print("Enter shift value: ");
                    int shiftEncode = sc.nextInt();
                    sc.nextLine();

                    String encoded = encode(messageToEncode, shiftEncode);
                    System.out.println("Encoded Message: " + encoded);
                    break;

                case 2: // Decode
                    System.out.print("Enter the message to decode: ");
                    String messageToDecode = sc.nextLine();
                    System.out.print("Enter shift value: ");
                    int shiftDecode = sc.nextInt();
                    sc.nextLine();

                    String decoded = decode(messageToDecode, shiftDecode);
                    System.out.println("Decoded Message: " + decoded);
                    break;

                case 3: // Exit
                    System.out.println("Exiting program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 3);

        sc.close();
    }
}
