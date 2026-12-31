class NumberPattern {
    public static void main(String args[]) {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i * 2 - 1; j++) {
                if (j % 2 == 0) {
                    continue;
                }
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}