package solutions.week11_sample_lab_exam.apps;

import solutions.week11_sample_lab_exam.entities.Product;
import solutions.week11_sample_lab_exam.entities.SaleProduct;

import java.util.ArrayList;
import java.util.Arrays;

public class SaleProductTester {
    static void main(String[] args) {
        SaleProduct sp1 = new SaleProduct("PROD_001", "Sale Product 1", "CDs", 10.99, 20);
        SaleProduct sp2 = new SaleProduct("PROD_002", "Sale Product 2", "CDs", 12.99, 10);
        SaleProduct sp3 = new SaleProduct("PROD_003", "Sale Product 3", "DVDs", 14.99, 60);
        SaleProduct sp4 = new SaleProduct("PROD_004", "Sale Product 4", "CDs", 6.99, 15);

        Product p1 = new Product("PROD_005", "Product 1", "DVDs", 11.49);
        Product p2 = new Product("PROD_006", "Product 2", "CDs", 5.49);

        ArrayList<Product> products = new ArrayList<>(Arrays.asList(sp1, sp2, sp3, sp4, p1, p2));

        ProductTester.printProducts(products);
    }
}
