package solutions.week11_sample_lab_exam.apps;

import solutions.week11_sample_lab_exam.entities.Product;

import java.util.ArrayList;
import java.util.Arrays;

public class ProductTester {
    static void main(String[] args) {

        Product p1 = new Product("PROD_001", "Product 1", "DVDs", 11.49);

        Product p2 = new Product("PROD_002", "Product 2", "CDs", 5.49);

        Product p3 = new Product("PROD_003", "Product 3", "CDs", 8.79);

        Product p4 = new Product("PROD_004", "Product 4", "CDs", 7.50);

        ArrayList<Product> products = new ArrayList<>(Arrays.asList(p1, p2, p3, p4));

        printProducts(products);
    }

    public static void printProducts(ArrayList<Product> products){
        System.out.println("Product list: ");
        for (Product product : products) {
            System.out.println(product);
        }
        System.out.println("--------------------------");
    }
}
