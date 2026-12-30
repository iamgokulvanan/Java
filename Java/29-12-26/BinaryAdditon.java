
class BinaryAdditon {

    static void addBinary(String a, String b) {

        int i = a.length() - 1;
        int j = b.length() - 1;

        int c = 0;
        int b1, b2, sum;

        String res = "";

        while (i >= 0 || j >= 0 || c != 0) {

            b1 = (i >= 0) ? a.charAt(i) - '0' : 0;
            b2 = (j >= 0) ? b.charAt(j) - '0' : 0;

            sum = b1 + b2 + c;

            c = sum / 2;

            res = (sum % 2) + res;

            i--;
            j--;
        }

        System.out.println(res);
    }

    public static void main(String[] args) {

        addBinary("1010", "1100");

    }
}
