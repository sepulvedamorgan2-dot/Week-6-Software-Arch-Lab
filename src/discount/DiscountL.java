package discount;

public class DiscountL implements DiscountType{
    @Override
    public double CalculateDiscountedBill(double originalBill) {
        return originalBill - (originalBill * 0.75);
    }
}
