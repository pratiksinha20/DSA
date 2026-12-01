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
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */