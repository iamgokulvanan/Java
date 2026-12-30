class Complement1 {
    public static void main(String args[]) {
        int n = -56;
        String binary = "";
        while (n > 0) {
            binary = (n % 2) + binary;
            n = n / 2;
        }
        while (binary.length() < 8) {
            binary = "0" + binary;
        }
        String ones = "";
        for (int i = 0; i < 8; i++) {
            if (binary.charAt(i) == '0')
                ones += "1";
            else
                ones += "0";
        }
        String twos = "";
        int carry = 1;
        for (int i = 7; i >= 0; i--) {
            int sum = (ones.charAt(i) - '0') + carry;
            twos = (sum % 2) + twos;
            carry = sum / 2;
        }
        System.out.println("Binary: " + binary);
        System.out.println(ones);
        System.out.println(twos);
    }
}