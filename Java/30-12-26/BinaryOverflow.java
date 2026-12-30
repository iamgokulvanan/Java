class BinaryOverflow {
    public static void main(String args[]) {
        String a = "1100";
        String b = "0101";
        int carry = 0;
        String result = "";
        for (int i = 3; i >= 0; i--) {
            int sum = (a.charAt(i) - '0')
                    + (b.charAt(i) - '0') + carry;
            result = (sum % 2) + result;
            carry = sum / 2;
        }
        System.out.println("Binary Sum: " + result);
        if (carry == 1) {
            System.out.println("Overflow Occurred");
        } else {
            System.out.println("No Overflow");
        }
    }
}