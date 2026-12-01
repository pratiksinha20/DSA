// Count ugly numbers <= x using inclusion-exclusion principle
        long count = x / a + x / b + x / c
                    - x / lcmAB - x / lcmBC - x / lcmAC
                    + x / lcmABC;
        return count >= n;
    private boolean feasible(long x) {

        return (int) firstTrueIndex;
    }

        }
            } else {
                left = mid + 1;
            }
                right = mid - 1;
                firstTrueIndex = mid;
            if (feasible(mid)) {

            long mid = left + (right - left) / 2;
        while (left <= right) {