import java.util.Scanner;
public class WorkingHours {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter day number(1-7);");
        int day = sc.nextInt();
        switch(day){
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("Working Hours 9AM - 5PM");
                break;
            case 6:
                System.out.println("Working Hours 9AM - 1PM");
                break;
            case 7:
                System.out.println("Sunday - Holiday");
                break;
            default:
                System.out.println("Invalid Choice");
            }
            sc.close();
    }
}
