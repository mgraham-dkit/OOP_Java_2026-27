package solutions.week11_sample_lab_exam.apps;

import solutions.week11_sample_lab_exam.entities.Order;
import solutions.week11_sample_lab_exam.entities.Product;
import solutions.week11_sample_lab_exam.entities.SaleProduct;

import java.util.ArrayList;
import java.util.Arrays;

public class OrderSystem {
    static void main(String[] args) {
        // Create products
        Product p1 = new Product("PROD_001", "Product 1", "DVDs", 11.49);
        Product p2 = new Product("PROD_002", "Product 2", "CDs", 5.49);
        Product p3 = new Product("PROD_003", "Product 3", "CDs", 8.79);
        Product p4 = new Product("PROD_004", "Product 4", "CDs", 7.50);

        // Create sale products
        SaleProduct sp1 = new SaleProduct("PROD_005", "Sale Product 1", "CDs", 10.99, 20);
        SaleProduct sp2 = new SaleProduct("PROD_006", "Sale Product 2", "CDs", 12.99, 10);
        SaleProduct sp3 = new SaleProduct("PROD_007", "Sale Product 3", "DVDs", 14.99, 60);

        // Add to list:
        ArrayList<Product> products = new ArrayList<>(Arrays.asList(p1, p2, p3, p4, sp1, sp2, sp3));

        // Create and display order
        Order myOrder = new Order("Michelle", products);
        System.out.println("Order information: ");
        // Note: This will produce a very ugly output that is not fit for a user!
        // However, we don't have the methods needed to facilitate printing a better one.
        // (We don't have a getter for the order items, and we don't have a display method
        // in Order that can do it better for us).
        System.out.println(myOrder);

        // Get sale items and display them
        ArrayList<SaleProduct> mySaleProducts = myOrder.getSaleItems();
        printSaleProducts(mySaleProducts);

        double totalOrderPrice = myOrder.calcTotal();
        System.out.println("The total price for this order is: €" + totalOrderPrice);
    }

    public static void printSaleProducts(ArrayList<SaleProduct> products){
        System.out.println("List of Products on Sale: ");
        for (SaleProduct product : products) {
            System.out.println(product);
        }
        System.out.println("--------------------------");
    }
}
