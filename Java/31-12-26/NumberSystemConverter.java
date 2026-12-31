import java.util.Scanner;
class NumberSystemConverter {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int n = sc.nextInt();
        System.out.println("\n1. Binary");
        System.out.println("2. Octal");
        System.out.println("3. Hexadecimal");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        int num = n;
        String result = "";
        String digits = "0123456789ABCDEF";
        switch (choice) {
            case 1:
                while (num > 0) {
                    int rem = num % 2;
                    result = rem + result;
                    num = num / 2;
                }
                System.out.println("Binary: " + result);
                break;
            case 2:
                while (num > 0) {
                    int rem = num % 8;
                    result = rem + result;
                    num = num / 8;
                }
                System.out.println("Octal: " + result);
                break;
            case 3:
                while (num > 0) {
                    int rem = num % 16;
                    result = digits.charAt(rem) + result;
                    num = num / 16;
                }
                System.out.println("Hexadecimal: " + result);
                break;
            default:
                System.out.println("Invalid Choice!");
        }
        sc.close();
    }
}