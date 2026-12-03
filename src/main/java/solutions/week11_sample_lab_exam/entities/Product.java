package solutions.week11_sample_lab_exam.entities;

public class Product {
    private String productId;
    private String productName;
    private String productCategory;
    private double productPrice;

    public Product(String productId, String productName, String productCategory, double productPrice) {

        if(productcategory == null || productcategory.isBlank()){
            System.out.println("Category cannot be blank. Defaulting to DEFAULT");
            productCategory = "DEFAULT";
        }

        if(productPrice < 0){
            System.out.println("Product price cannot be less than 0. Discount for product "
                    + productId + " has been defaulted to 0");
            productPrice = 0;
        }

        this.productId = productId;
        this.productName = productName;
        this.productCategory = productCategory;
        this.productPrice = productPrice;
    }

    private static boolean isNullString(String text) {
        return text == null || text.isBlank();
    }

    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getProductCategory() {
        return productCategory;
    }

    public double getProductPrice() {
        return productPrice;
    }

    @Override
    public String toString() {
        return "Product{" +
                "productId='" + productId + '\'' +
                ", productname='" + productName + '\'' +
                ", productcategory='" + productCategory + '\'' +
                ", productprice=" + productPrice +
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
