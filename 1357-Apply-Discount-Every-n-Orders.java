class Cashier {
    int n;
    int discount;
    Map<Integer, Integer> map;
    int count = 0;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.discount=discount;
        map = new HashMap<>();
        for(int i=0; i<products.length; i++){
            map.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        count++;
        double bill = 0;

        for(int i=0; i<product.length; i++){
            int id = product[i];
            int price = amount[i];
            
            bill += map.get(id) * price;
        }
        if(count == n){
            count = 0;
            bill = bill * ((100 - discount) / 100.0);
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */