class NumberCombination {
    public static void main(String args[]) {
        int count = 0;
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                for (int k = 1; k <= 5; k++) {
                    if (i == j || j == k || i == k) {
                        continue;
                    }
                    if ((i + j + k) % 2 == 0) {
                        continue;
                    }
                    int num = i * 100 + j * 10 + k;
                    System.out.println(num);
                    count++;
                    if (count == 10) {
                        break;
                    }
                }
                if (count == 10) {
                    break;
                }
            }
            if (count == 10) {
                break;
            }
        }
    }
}