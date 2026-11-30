import java.util.HashMap;
import java.util.Map;

class Cashier {
    private final int n;
    private final double discountFactor;
    private final Map<Integer, Integer> priceMap;
    private int customerCount = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discountFactor = (100.0 - discount) / 100.0;
        this.priceMap = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            priceMap.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        long subtotal = 0;

        for (int i = 0; i < product.length; i++) {
            subtotal += (long) amount[i] * priceMap.get(product[i]);
        }

        if (++customerCount % n == 0) {
            return subtotal * discountFactor;
        }

        return subtotal;
    }
}