class DecimalHexa{
    static void convertHexa(int n){
        String b = "";
         char h[] ={'0','1','2','3','4','5','6','7','8','9','A','B','C','D','E','F'};
        while(n>0){
            int r = n%16;
            b = h[r] + b;
            n = n/16;
        }
        System.out.println(b);
    }
    public static void main(String args[]){
        convertHexa(254);
    }
}