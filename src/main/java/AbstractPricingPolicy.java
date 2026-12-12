public abstract class AbstractPricingPolicy implements PricingPolicy {
    private final String name;
    protected AbstractPricingPolicy(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
    protected abstract int doCalculate(DeliveryOrder order);
    @Override
    public final int calculate(DeliveryOrder order){
        if (order == null) {
            throw new IllegalArgumentException("Заказ не должен быть null");
        }
        return doCalculate(order);
    }
}
