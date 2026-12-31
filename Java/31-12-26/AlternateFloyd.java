import java.util.Scanner;
class AlternateFloyd {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();
        int num = 1;
        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= i; j++) {
                if(i % 2 == 1) {
                    while(num % 2 == 0) {
                        num++;
                    }
                }
                else {
                    while(num % 2 != 0) {
                        num++;
                    }
                }
                System.out.print(num + " ");
                num++;
            }
            System.out.println();
        }
    }
}