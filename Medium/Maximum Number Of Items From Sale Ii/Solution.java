return free;
    }

    // Main method for quick testing
    public static void main(String[] args) {
        MaximumItemsFromSaleII solver = new MaximumItemsFromSaleII();

        int[][] items = {
            {1, 6},
            {2, 4},
            {3, 5}
        };
        int budget = 19;

        int result = solver.maximumItems(items, budget);
        System.out.println("Maximum total copies: " + result); // Expected: 5
    }
}