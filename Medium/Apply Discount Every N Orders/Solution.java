this.discountPercentage = discount;
        this.n = n;
    public Cashier(int n, int discount, int[] products, int[] prices) {
     */
     * @param prices - Array of corresponding product prices

    /**
     * Constructor to initialize the cashier system
     * @param n - Every nth customer receives a discount
     * @param discount - The discount percentage to apply
     * @param products - Array of product IDs
    private int n;
    // Discount percentage to apply
    private int discountPercentage;
    // Map to store product ID to price mapping
    private Map<Integer, Integer> productPriceMap = new HashMap<>();
class Cashier {
    // Counter to track the number of customers
    private int customerCount;
    // Every nth customer gets a discount