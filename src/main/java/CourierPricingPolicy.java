public class CourierPricingPolicy implements PricingPolicy {
    @Override
    public int calculate(DeliveryOrder order) {
        if (order == null) {
            throw new IllegalArgumentException("Заказ не должен быть null");
        }
        return DeliveryPricing.calculate(order.getAmount(), order.getDistanceKm(), order.isExpress());
    }
}
