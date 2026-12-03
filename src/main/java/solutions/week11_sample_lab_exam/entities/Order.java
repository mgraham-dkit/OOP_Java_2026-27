package solutions.week11_sample_lab_exam.entities;

import java.sql.Array;
import java.util.ArrayList;

public class Order {
    private static int orderCount;
    private int orderId;
    private String customerName;
    private ArrayList<Product> orderedItems;

    public Order(String customerName, ArrayList<Product> orderedItems) {
        if(isNull(customerName)) {
            System.out.println("Customer name cannot be blank. Defaulting to DEFAULT");
            customerName = "DEFAULT";
        }

        orderCount++;
        this.orderId = orderCount;

        this.customerName = customerName;
        this.orderedItems = new ArrayList<Product>();

        for (Product orderedItem : orderedItems) {
            if(orderedItem != null){
                this.orderedItems.add(orderedItem);
            }
        }
    }

    private static boolean isNull(String customerName) {
        return customerName == null || customerName.isBlank();
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", customerName='" + customerName + '\'' +
                ", orderedItems=" + orderedItems +
                '}';
    }

    @Override
    public final boolean equals(Object o) {
        if (!(o instanceof Order order)) return false;

        return orderId == order.orderId;
    }

    @Override
    public int hashCode() {
        return orderId;
    }

    public double calcTotal(){
        double total = 0;
        for (Product orderedItem : orderedItems) {
            if(orderedItem instanceof SaleProduct saleItem){
                total = total + saleItem.getSalePrice();
            }else{
                total = total + orderedItem.getProductprice();
            }
        }

        return total;
    }

    public ArrayList<SaleProduct> getSaleItems(){
        ArrayList<SaleProduct> saleItems = new ArrayList<>();

        for (Product orderedItem : orderedItems) {
            if(orderedItem instanceof SaleProduct saleItem){
                saleItems.add(saleItem);
            }
        }

        return saleItems;
    }

    // Bonus method showing how to DO SOMETHING only with objects of a specific type
    public ArrayList<SaleProduct> getHalfOffItems(){
        ArrayList<SaleProduct> saleItems = new ArrayList<>();

        for (Product orderedItem : orderedItems) {
            if(orderedItem instanceof SaleProduct saleItem){
                if(saleItem.getDiscount() >= 50) {
                    saleItems.add(saleItem);
                }
            }
        }

        return saleItems;
    }
}
