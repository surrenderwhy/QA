public class PickupPricingPolicy extends AbstractPricingPolicy {
    public PickupPricingPolicy() {
        super("pickup");
    }
    @Override
    protected int doCalculate(DeliveryOrder order) {
        return 0;
    }
}
