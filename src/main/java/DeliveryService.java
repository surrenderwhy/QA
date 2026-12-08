public class DeliveryService {
//тип поля — интерфейс
    private final PricingPolicy policy;
//конструктор принимает PricingPolicy
    public DeliveryService(PricingPolicy policy) {
        if (policy == null) {
            throw new IllegalArgumentException("Политика не должна быть null");
        }
        this.policy = policy;
    }

    public int calculate(DeliveryOrder order) {
        // делегируем работу
        return policy.calculate(order);
    }
}
