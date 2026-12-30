class DecimalOctal{
    static void convertOctal(int n){
        String res = "";
        while(n>0){
            int rem = n%8;
            res = rem + res;
            n = n/8;
        }
        System.out.println(res);
    }
    public static void main(String args[]){
        convertOctal(39);
    }
}