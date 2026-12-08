package discount;

public class DiscountS implements DiscountType{

    @Override
    public double CalculateDiscountedBill(double originalBill) {
        return originalBill - (originalBill * 0.1);
    }
}
