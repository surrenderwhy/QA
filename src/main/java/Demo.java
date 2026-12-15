public class Demo{
    public static void main(String[] args) {
        // создаем объект заказа (наши данные)
        DeliveryOrder order = new DeliveryOrder(10,10,true);
        // создаем сами политики
        // тип переменной — интерфейс PricingPolicy
        PricingPolicy courier = new CourierPricingPolicy();
        PricingPolicy pickup = new PickupPricingPolicy();
        // создаем сервис
        // передаем в конструктор сервиса политику курьера
        // композиция + внедрение зависимости
        // сервис сам не создает политику, он ее принимает снаружи
        DeliveryService courierService = new DeliveryService(courier);
        DeliveryService pickupService = new DeliveryService(pickup);

        System.out.println(courierService.calculate(order));
        System.out.println(pickupService.calculate(order));
    }
}

