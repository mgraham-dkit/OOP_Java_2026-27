package solutions.week11_sample_lab_exam.entities;

public class SaleProduct extends Product{
    private double discount;

    public SaleProduct(String productId, String productname, String productcategory, double productprice, double discount) {
        super(productId, productname, productcategory, productprice);
        if(discount < 0) {
            System.out.println("Discount cannot be less than 0. Discount for product " + getProductId() + " has been " +
                    "defaulted to 0");
            discount = 0;
        }else if(discount > 99){
            System.out.println("Discount cannot be 100 or more. Discount for product "+
                    getProductId() + " has been defaulted to 99");
            discount = 99;
        }
        this.discount = discount;
    }

    public double getDiscount() {
        return discount;
    }

    @Override
    public final boolean equals(Object o) {
        if (!(o instanceof SaleProduct that)) return false;
        if (!super.equals(o)) return false;

        return Double.compare(discount, that.discount) == 0;
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + Double.hashCode(discount);
        return result;
    }

    @Override
    public String toString() {
        return "SaleProduct{" +
                "discount=" + discount +
                "} " + super.toString();
    }

    public double getSalePrice(){
        double totalDiscount = this.getProductprice() * (discount/100);
        return this.getProductprice() - totalDiscount;
    }
}
