package com.com.leetcode.nov;

import java.util.HashMap;
import java.util.Map;

public class Cashier {
    private Map<Integer, Integer> prodPrice;
    private int [] products;
    private int [] prices;
    private int discount;
    private int n;
    private int customerCount=0;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        prodPrice = new HashMap<>();
        this.products = products;
        this.prices = prices;
        this.discount = discount;
        this.n = n;
        for(int i=0;i<products.length;i++){
            prodPrice.put(products[i]-1,prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;
        int size = product.length;
        int [] priceArray = new int[size];
        for(int j=0;j<size;j++){
            priceArray[j] = prodPrice.get(product[j]-1);
        }
        double finalCost = 0.0;
        for(int i=0;i<size;i++){
            double cost = priceArray[i]*amount[i];
            finalCost +=cost;
        }
        if(customerCount%n==0){
           double temp = 100-discount;
           temp = temp/100;
           finalCost *=temp;
        }
        return finalCost;
    }
}
