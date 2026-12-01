double totalBill = 0.0;
      
        customerCount++;
        int applicableDiscount = (customerCount % n == 0) ? discountPercentage : 0;
    public double getBill(int[] product, int[] amount) {

    }
        }
            productPriceMap.put(products[i], prices[i]);
        for (int i = 0; i < products.length; i++) {
      
        this.discountPercentage = discount;
    
        for (int i = 0; i < product.length; i++) {
            int productId = product[i];
            int quantity = amount[i];
          
            int subtotal = productPriceMap.get(productId) * quantity;
         
            totalBill += subtotal - (applicableDiscount * subtotal) / 100.0;
        }