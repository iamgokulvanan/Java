import java.util.Scanner;
class PasswordValidation {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String password = "java123";
        for(int i = 1; i <= 3; i++) {
            System.out.print("Enter Password: ");
            String input = sc.next();
            if(input.equals(password)) {
                System.out.println("Correct Password!");
                System.out.println("Login Successful");
                break;
            }
            else {
                System.out.println("Incorrect Password!");
                if(i == 3) {
                    System.out.println("Maximum Attempts Reached!");
                    System.out.println("Access Denied");
                }
                else {
                    System.out.println("Attempts Remaining: " + (3 - i));
                }
            }
        }
    }
}