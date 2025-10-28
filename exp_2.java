import java.util.Scanner;

public class Main {

    // Perform XOR operation
    static String xorOperation(String a, String b) {
        StringBuilder result = new StringBuilder();
        for (int i = 1; i < b.length(); i++) {
            result.append(a.charAt(i) == b.charAt(i) ? '0' : '1');
        }
        return result.toString();
    }

    // Perform Mod-2 Division
    static String mod2Division(String dividend, String divisor) {
        int pick = divisor.length();
        String tmp = dividend.substring(0, pick);

        while (pick < dividend.length()) {
            if (tmp.charAt(0) == '1') {
                tmp = xorOperation(divisor, tmp) + dividend.charAt(pick);
            } else {
                tmp = xorOperation("0".repeat(pick), tmp) + dividend.charAt(pick);
            }
            pick++;
        }

        if (tmp.charAt(0) == '1') {
            tmp = xorOperation(divisor, tmp);
        } else {
            tmp = xorOperation("0".repeat(divisor.length()), tmp);
        }

        return tmp;
    }

    // Append CRC to data
    static String encodeData(String data, String generator) {
        int l_gen = generator.length();
        String appended_data = data + "0".repeat(l_gen - 1);
        String remainder = mod2Division(appended_data, generator);
        return data + remainder;
    }

    // Verify CRC at receiver
    static boolean checkData(String received, String generator) {
        String remainder = mod2Division(received, generator);
        return remainder.equals("0".repeat(generator.length() - 1));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter binary data to send: ");
        String data = scanner.nextLine();

        System.out.print("Enter generator polynomial (in binary): ");
        String generator = scanner.nextLine();

        // Sender Side
        String encoded = encodeData(data, generator);
        System.out.println("\nEncoded data sent: " + encoded);

        // Simulate transmission
        String received = encoded;
        System.out.print("Introduce error in received data? (y/n): ");
        char errorChoice = scanner.next().charAt(0);

        if (errorChoice == 'y' || errorChoice == 'Y') {
            // Flip first bit to simulate error
            char[] receivedArray = received.toCharArray();
            receivedArray[0] = (receivedArray[0] == '0') ? '1' : '0';
            received = new String(receivedArray);
            System.out.println("Received data (with error): " + received);
        } else {
            System.out.println("Received data (no error): " + received);
        }

        // Receiver Side
        if (checkData(received, generator)) {
            System.out.println("\nResult: No Error Detected (Transmission Successful)");
        } else {
            System.out.println("\nResult: Error Detected in Received Data!");
        }

        scanner.close();
    }
}