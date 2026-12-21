package gr.aueb.cf.ch2;

/**
 * Expressions Demo
 */
public class ExpressionsApp {
    public static void main(String[] args) {
        int wallet = 58;
        int productCost = 10;
        int productsCount = 5;
        int totalCost = 0;

        totalCost = productCost * productsCount;
        wallet -= totalCost;      //wallet = wallet - totalCost;

        productsCount++;
        productsCount--;
        wallet = 100;    //wallet = wawllet + 100

        System.out.printf("Product Count = %d, Product Cost = %d\n , ProductsCount, ProductCost");
        System.out.printf("Wallet: %d", wallet);

    }
}
