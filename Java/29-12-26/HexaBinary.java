class HexaToBinary {
    static void convert(String hex) {
        int decimal = Integer.parseInt(hex, 16);
        String binary = "";
        while(decimal > 0) {
            int rem = decimal % 2;
            binary = rem + binary;
            decimal = decimal / 2;
        }
        System.out.println(binary);
    }
    public static void main(String args[]) {
        convert("2F");
    }
}
