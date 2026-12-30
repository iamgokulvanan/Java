class BinaryParity {
    public static void main(String args[]) {
        int n = 25;
        int temp = n;
        String binary = "";
        int count = 0;
        while (temp > 0) {
            int rem = temp % 2;
            if (rem == 1) {
                count++;
            }
            binary = rem + binary;
            temp = temp / 2;
        }
        System.out.println("Binary: " + binary);
        System.out.println("Number of 1s: " + count);
        if (count % 2 == 0) {
            System.out.println("Even Parity");
        } else {
            System.out.println("Odd Parity");
        }
    }
}