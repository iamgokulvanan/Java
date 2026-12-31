import java.util.Scanner;
class StudentMarks {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int marks, sum = 0, count = 0;
        for(int i = 1; i <= 10; i++) {
            System.out.print("Enter marks of student " + i + ": ");
            marks = sc.nextInt();
            if(marks == -1) {
                break;
            }
            if(marks < 0 || marks > 100) {
                System.out.println("Invalid Marks! Skipping...");
                continue;
            }
            sum = sum + marks;
            count++;
        }
        if(count > 0) {
            double average = (double) sum / count;
            System.out.println("\nTotal Valid Students: " + count);
            System.out.println("Total Marks: " + sum);
            System.out.println("Average Marks: " + average);
        }
        else {
            System.out.println("No valid marks entered.");
        }
    }
}