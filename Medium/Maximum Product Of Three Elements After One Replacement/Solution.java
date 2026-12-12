// Candidate 1: product of the two smallest values
        // (two negatives can yield a large positive product).
        long productSmallest = smallest * secondSmallest * 
        scale;

        // Candidate 2: product of the two largest values.
        long productLargest = secondLargest * largest * scale;

        // Candidate 3: mix of the smallest and the largest,
        // negating to capture another possible maximum.
        long productMixed = -smallest * largest * scale;

        // Return the maximum among the three candidates.
        return Math.max(Math.max(productSmallest, 
        productLargest), productMixed);
    }
}