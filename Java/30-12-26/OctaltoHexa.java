class OctaltoHexa {
    public static void main(String args[]) {
        int octal = 150;
        int decimal = 0;
        int power = 1;
        while (octal > 0) {
            int rem = octal % 10;
            decimal = decimal + rem * power;
            power = power * 8;
            octal = octal / 10;
        }
        int n = decimal;
        String result = "";
        while (n > 0) {
            int rem = n % 16;
            if (rem < 10) {
                result = rem + result;
            } else {
                result = (char) (rem + 55) + result;
            }
            n = n / 16;
        }
        System.out.println(result);
    }
}