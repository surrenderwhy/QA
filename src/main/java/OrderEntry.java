public class OrderEntry {
    private final long id;
    private final DeliveryOrder order;
    private final DeliveryAddress address;

    public OrderEntry (long id, DeliveryOrder order, DeliveryAddress address) {
        //проверка полей на пробелы и пустые строки
        if (id <= 0 ) {
            throw new IllegalArgumentException("id не может быть отрицательным или равным нулю");
        }
        if (order == null) {
            throw new IllegalArgumentException("Заказ не может быть null");
        }
        if (address == null) {
            throw new IllegalArgumentException("Адрес не может быть null");
        }
        //с помощью зис ссылаюсь на приватные поля и с помощью трим убриаю пробелы в строках
        this.id = id;
        this.order = order;
        this.address = address;
    }
    // Возвращают значения приватных полей (доступ только на чтение)
    public long getId (){
        return id;
    }
    public DeliveryOrder getOrder (){
        return order;
    }
    public DeliveryAddress getAddress (){
        return address;
    }

}
