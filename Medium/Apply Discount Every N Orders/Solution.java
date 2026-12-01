double totalBill = 0.0;
    
        for (int i = 0; i < product.length; i++) {
            int productId = product[i];
            int quantity = amount[i];
          
            // Calculate subtotal for this product
            int subtotal = productPriceMap.get(productId) * quantity;
          
            // Apply discount if applicable and add to total bill
            totalBill += subtotal - (applicableDiscount * subtotal) / 100.0;
        }
      
        return totalBill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such: