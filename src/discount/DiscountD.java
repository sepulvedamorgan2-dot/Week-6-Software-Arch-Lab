package discount;

public class DiscountD implements DiscountType{
    @Override
    public double CalculateDiscountedBill(double originalBill) {
        return originalBill - (originalBill * 0.5);
    }
}
