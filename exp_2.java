import java.util.Scanner;

public class SimpleCRC {

    // XOR operation between two binary strings
    static String xor(String a, String b) {
        StringBuilder result = new StringBuilder();
        for (int i = 1; i < b.length(); i++) {
            result.append(a.charAt(i) == b.charAt(i) ? '0' : '1');
        }
        return result.toString();
    }

    // Perform Mod-2 division (like binary long division)
    static String mod2Div(String dividend, String divisor) {
        int len = divisor.length();
        String temp = dividend.substring(0, len);

        while (len < dividend.length()) {
            // If leftmost bit is 1, do XOR with divisor, else XOR with 0s
            if (temp.charAt(0) == '1')
                temp = xor(divisor, temp) + dividend.charAt(len);
            else
                temp = xor("0".repeat(divisor.length()), temp) + dividend.charAt(len);
            len++;
        }

        // Final step after last bit
        if (temp.charAt(0) == '1')
            temp = xor(divisor, temp);
        else
            temp = xor("0".repeat(divisor.length()), temp);

        return temp;
    }

    // Encode data by appending CRC remainder
    static String encode(String data, String generator) {
        String appended = data + "0".repeat(generator.length() - 1);
        String remainder = mod2Div(appended, generator);
        return data + remainder;  // Final encoded data
    }

    // Check if received data is error-free
    static boolean isValid(String received, String generator) {
        String remainder = mod2Div(received, generator);
        return remainder.equals("0".repeat(generator.length() - 1));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter binary data: ");
        String data = sc.nextLine();

        System.out.print("Enter generator polynomial (binary): ");
        String generator = sc.nextLine();

        // Sender side
        String encoded = encode(data, generator);
        System.out.println("\nEncoded Data: " + encoded);

        // Simulate received data
        System.out.print("Do you want to introduce error? (y/n): ");
        char ch = sc.next().charAt(0);
        String received = encoded;

        if (ch == 'y' || ch == 'Y') {
            // Flip one bit to simulate an error
            char[] arr = received.toCharArray();
            arr[0] = (arr[0] == '0') ? '1' : '0';
            received = new String(arr);
            System.out.println("Received Data (with error): " + received);
        } else {
            System.out.println("Received Data (no error): " + received);
        }

        // Receiver side
        if (isValid(received, generator))
            System.out.println("\n✅ No Error Detected (Transmission Successful)");
        else
            System.out.println("\n❌ Error Detected in Received Data!");

        sc.close();
    }
}
