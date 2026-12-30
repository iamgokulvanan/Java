class DecimalBinary{
    static void convertBinary(int n){
        String res = "";
        while(n>0){
            int rem = n % 2;
            res = rem + res;
            n = n/2;
        }
        System.out.println(res);
    }
    public static void main(String args[]){
        convertBinary(56);
    }
}
