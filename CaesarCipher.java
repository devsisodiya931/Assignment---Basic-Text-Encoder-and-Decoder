import java.util.Scanner;

public class CaesarCipher {

    // method for encoding text
    public static String encode(String text, int shift) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (Character.isUpperCase(ch)) {
                // shift uppercase letters
                char c = (char) ((ch - 'A' + shift) % 26 + 'A');
                result += c;
            } else if (Character.isLowerCase(ch)) {
                // shift lowercase letters
                char c = (char) ((ch - 'a' + shift) % 26 + 'a');
                result += c;
            } else {
                // keep spaces, numbers, punctuation same
                result += ch;
            }
        }
        return result;
    }

    // method for decoding text
    public static String decode(String text, int shift) {
        // decoding is reverse of encoding
        return encode(text, 26 - (shift % 26));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Simple Text Encoder/Decoder =====");
            System.out.println("1. Encode Message");
            System.out.println("2. Decode Message");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            if (choice == 1) {
                System.out.print("Enter message to encode: ");
                String msg = sc.nextLine();
                System.out.print("Enter shift value: ");
                int shift = sc.nextInt();
                sc.nextLine();

                String encoded = encode(msg, shift);
                System.out.println("Encoded Message: " + encoded);

            } else if (choice == 2) {
                System.out.print("Enter message to decode: ");
                String msg = sc.nextLine();
                System.out.print("Enter shift value: ");
                int shift = sc.nextInt();
                sc.nextLine();

                String decoded = decode(msg, shift);
                System.out.println("Decoded Message: " + decoded);

            } else if (choice == 3) {
                System.out.println("Exiting... Thank You!");
            } else {
                System.out.println("Invalid choice, please try again!");
            }
        } while (choice != 3);

        sc.close();
    }
}
