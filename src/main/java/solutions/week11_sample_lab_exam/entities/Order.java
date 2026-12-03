package solutions.week11_sample_lab_exam.entities;

import java.sql.Array;
import java.util.ArrayList;

public class Order {
    private static int orderCount;
    private int orderId;
    private String customerName;
    private ArrayList<Product> orderedItems;

    public Order(String customerName, ArrayList<Product> orderedItems) {
        orderCount++;
        this.orderId = orderCount;
        if(customerName == null || customerName.isBlank()) {
            System.out.println("Customer name cannot be blank. Defaulting to DEFAULT");
            customerName = "DEFAULT";
        }

        this.customerName = customerName;
        this.orderedItems = new ArrayList<Product>();

        for (Product orderedItem : orderedItems) {
            if(orderedItem != null){
                orderedItems.add(orderedItem);
            }
        }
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
