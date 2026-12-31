import java.util.Scanner;
class Calculator{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st value:");
        int a = sc.nextInt();
        System.out.println("Enter 2nd value:");
        int b = sc.nextInt();
        System.out.println("Enter Operator(+,-,*,/,%):");
        char op = sc.next().charAt(0);
        switch(op){
            case '+':
                System.out.println("Addition:"+(a+b));
                break;
            case '-':
                System.out.println("Sub:"+(a-b));
                break;
            case '*':
                System.out.println("Mult:"+(a*b));
                break;
            case '/':
                if(b!=0){
                    System.out.println("Div:"+(a/b));
                }
                else{
                    System.out.println("Divisable by zero");
                }
                break;
             case '%':
                if(b!=0){
                    System.out.println("Module:"+(a/b));
                }
                else{
                    System.out.println("Divisable by zero");
                }
                break;
            default:
                System.out.println("Invalid Choice");

        }
        sc.close();
    }
}