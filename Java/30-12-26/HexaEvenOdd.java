class HexaEvenOdd {
    public static void main(String args[]) {
        String hex = "2AF";
        char last = hex.charAt(hex.length() - 1);
        int value = 0;
        if (last >= '0' && last <= '9') {
            value = last - '0';
        }
        else if (last >= 'A' && last <= 'F') {
            value = last - 'A' + 10;
        }
        else if (last >= 'a' && last <= 'f') {
            value = last - 'a' + 10;
        }
        if (value % 2 == 0) {
            System.out.println("Even Number");
        } else {
            System.out.println("Odd Number");
        }
    }
} 