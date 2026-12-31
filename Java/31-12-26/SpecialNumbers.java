class SpecialNumbers {
    public static void main(String args[]) {
        int count = 0;
        for(int i = 1; i <= 1000; i++) {
            int n = i;
            int sum = 0;
            while(n > 0) {
                int digit = n % 10;
                sum = sum + digit;
                n = n / 10;
            }
            if(sum % 5 != 0) {
                continue;
            }
            System.out.println(i);
            count++;
            if(count == 5) {
                break;
            }
        }
    }
}