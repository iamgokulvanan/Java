class DecimalHexa1 {
    static void convert(int n) {
        char arr[] = "0123456789ABCDEF".toCharArray();

        String res = "";

        while (n > 0) {
            int rem = n % 16;
            res = arr[rem] + res;
            n = n / 16;
        }

        System.out.println(res);
    }

    public static void main(String args[]) {
        convert(254);
    }
}