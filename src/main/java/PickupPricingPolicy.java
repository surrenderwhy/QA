public class PickupPricingPolicy implements PricingPolicy {
    @Override
    public int calculate(DeliveryOrder order) {
        if (order == null) {
            throw new IllegalArgumentException("Заказ не должен быть null");
        }
        return 0;
    }
}
