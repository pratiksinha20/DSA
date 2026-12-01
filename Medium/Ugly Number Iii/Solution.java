}

    // Test cases
    public static void main(String[] args) {
        int[][] testCases = {
            {3, 2, 3, 5},   // Expected: 4
            {4, 2, 3, 4},   // Expected: 6
            {5, 2, 11, 13}, // Expected: 10
            {1000000000, 2, 217983653, 336916467} // Large case
        };

        for (int[] tc : testCases) {
            int n = tc[0], a = tc[1], b = tc[2], c = tc[3];
            int result = nthUglyNumber(n, a, b, c);
            System.out.printf("n=%d, a=%d, b=%d, c=%d => %d%n", n, a, b, c, result);
        }
    }
}