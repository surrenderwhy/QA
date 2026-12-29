public class OrderDraft {
    //создаю поля DeliveryOrder, DeliveryAddress и DeliveryMode
    private final DeliveryOrder order;
    private final DeliveryAddress address;
    private final DeliveryMode mode;

    //конструктор с параметрами
    public OrderDraft (DeliveryOrder order, DeliveryAddress address, DeliveryMode mode) {
        //проверка полей на пробелы и пустые строки
        if (order == null) {
            throw new IllegalArgumentException("Заказ не может быть null");
        }
        if (address == null) {
            throw new IllegalArgumentException("Адрес не может быть null");
        }
        if (mode == null) {
            throw new IllegalArgumentException("Формат доставки не может быть null");
        }
        //с помощью зис ссылаюсь на приватные поля
        this.order = order;
        this.address = address;
        this.mode = mode;
    }
    //с помощью геттеров возвращаю значения
    public DeliveryOrder getOrder(){
        return order;
    }
    public DeliveryAddress getAddress(){
        return address;
    }
    public DeliveryMode getMode(){
        return mode;
    }
}
