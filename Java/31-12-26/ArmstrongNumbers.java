class ArmstrongNumbers {
    public static void main(String args[]) {
        int count = 0;
        for (int num = 1; num <= 10000; num++) {
            int temp = num;
            int digits = 0;
            int sum = 0;
            int t = num;
            while (t > 0) {
                digits++;
                t = t / 10;
            }
            while (temp > 0) {
                int rem = temp % 10;
                int power = 1;
                for (int i = 1; i <= digits; i++) {
                    power = power * rem;
                }
                sum = sum + power;
                temp = temp / 10;
            }
            if (sum != num) {
                continue;
            }
            System.out.println(num);
            count++;
            if (count == 20) {
                break;
            }
        }
    }
}