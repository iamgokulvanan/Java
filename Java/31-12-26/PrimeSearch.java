import java.util.Scanner;
class PrimeSearch {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter starting limit: ");
        int start = sc.nextInt();
        System.out.print("Enter ending limit: ");
        int end = sc.nextInt();
        System.out.println("Prime Numbers:");
        for(int i = start; i <= end; i++) {
            if(i > 100)
                break;
            if(i < 2)
                continue;
            int count = 0;
            for(int j = 2; j < i; j++) {
                if(i % j == 0) {
                    count++;
                    break;
                }
            }
            if(count > 0)
                continue;
            System.out.print(i + " ");
        }
    }
}