class OctalToBinary {
    static void convert(int n) {
        String binary = "";
        while (n > 0) {
            int rem = n % 10;
            String[] arr = {
                "000", "001", "010", "011",
                "100", "101", "110", "111"
            };
            binary = arr[rem] + binary;
            n = n / 10;
        }
        System.out.println(binary);
    }
    public static void main(String args []){
        convert(25);
    }
}