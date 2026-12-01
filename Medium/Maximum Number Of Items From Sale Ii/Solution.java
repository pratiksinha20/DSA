/**
     * Calculate free copies based on divisibility rule:
     * If factor_x divides factor_y, each purchased copy of x gives one free copy of y.
     */
    private int calculateFreeCopies(int[][] items, int[] purchased) {
        int free = 0;
        int n = items.length;
        for (int i = 0; i < n; i++) {
            if (purchased[i] > 0) {
                for (int j = 0; j < n; j++) {
                    if (i != j && items[j][0] % items[i][0] == 0) {
                        free += purchased[i];
                    }
                }
            }
        }
        return free;
    }

    // Main method for quick testing