class ConsecutiveOnes {
    public static void main(String args[]) {
        int n = 31;
        int temp = n;
        String binary = "";
        while (temp > 0) {
            int rem = temp % 2;
            binary = rem + binary;
            temp = temp / 2;
        }
        int count = 0;
        int max = 0;
        for (int i = 0; i < binary.length(); i++) {
            if (binary.charAt(i) == '1') {
                count++;
                if (count > max) {
                    max = count;
                }
            }
            else {
                count = 0;
            }
        }
        System.out.println("Binary: " + binary);
        System.out.println("Maximum Consecutive 1s: " + max);
    }
}