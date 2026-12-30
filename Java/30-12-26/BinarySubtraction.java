class BinarySubtraction {
    public static void main(String args[]) {
        String a = "1010";
        String b = "0011";
        String ones = "";
        for (int i = 0; i < b.length(); i++) {
            if (b.charAt(i) == '0') {
                ones = ones + "1";
            } else {
                ones = ones + "0";
            }
        }
        String twos = "";
        int carry = 1;
        for (int i = ones.length() - 1; i >= 0; i--) {
            int sum = (ones.charAt(i) - '0') + carry;
            twos = (sum % 2) + twos;
            carry = sum / 2;
        }
        String result = "";
        int i = a.length() - 1;
        int j = twos.length() - 1;
        carry = 0;
        while (i >= 0) {
            int sum = (a.charAt(i) - '0')
                    + (twos.charAt(j) - '0') + carry;
            result = (sum % 2) + result;
            carry = sum / 2;
            i--;
            j--;
        }
        System.out.println("2's Complement: " + twos);
        System.out.println("Subtraction Result: " + result);
    }
}