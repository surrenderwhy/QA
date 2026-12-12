public class CourierPricingPolicy extends AbstractPricingPolicy  {
    public CourierPricingPolicy() {
        super("сourier");
    }
    @Override
    protected int doCalculate(DeliveryOrder order) {
        return DeliveryPricing.calculate(order.getAmount(), order.getDistanceKm(), order.isExpress());
    }
}
