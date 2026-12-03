package solutions.week11_sample_lab_exam.entities;

public class Product {
    private String productId;
    private String productname;
    private String productcategory;
    private double productprice;

    public Product(String productId, String productname, String productcategory, double productprice) {

        if(productcategory == null || productcategory.isBlank()){
            System.out.println("Category cannot be blank. Defaulting to DEFAULT");
            productcategory = "DEFAULT";
        }

        if(productprice < 0){
            System.out.println("Product price cannot be less than 0. Discount for product "
                    + productId + " has been defaulted to 0");
            productprice = 0;
        }

        this.productId = productId;
        this.productname = productname;
        this.productcategory = productcategory;
        this.productprice = productprice;
    }

    public String getProductId() {
        return productId;
    }

    public String getProductname() {
        return productname;
    }

    public String getProductcategory() {
        return productcategory;
    }

    public double getProductprice() {
        return productprice;
    }

    @Override
    public String toString() {
        return "Product{" +
                "productId='" + productId + '\'' +
                ", productname='" + productname + '\'' +
                ", productcategory='" + productcategory + '\'' +
                ", productprice=" + productprice +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Product product)) return false;

        return productId.equals(product.productId);
    }

    @Override
    public int hashCode() {
        return productId.hashCode();
    }
}
