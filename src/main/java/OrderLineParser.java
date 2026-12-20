public class OrderLineParser {
    public static OrderDraft parse (String line) {
        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException("Строка не может быть null или пустой");
        }
        line = line.strip(); // String line = "amount;distance;mode;city;street;house";
        String[] arrayline = line.split(";" , -1 );
        // [amount;distance;mode;city;street;house]
        if (arrayline.length != 6) {
            throw new IllegalArgumentException("Неверное количество полей: ожидается 6");
        }

        String amount = arrayline[0].strip();
        String distance = arrayline[1].strip();
        String mode = arrayline[2].strip().toUpperCase();
        String city = arrayline[3].strip();
        String street = arrayline[4].strip();
        String house = arrayline[5].strip();
        // проверки только на почищенные переменные
        if (amount.isBlank() || distance.isBlank()  || mode.isBlank() || city.isBlank() || street.isBlank() || house.isBlank()) {
            throw new IllegalArgumentException("Поле ну может быть пустым");
        }
        if (!amount.matches("\\d+") || !distance.matches("\\d+") || !house.matches("\\d+")) {
            throw new IllegalArgumentException("Неверный формат данных у числового значения");
        }
        if (!mode.equalsIgnoreCase("STANDARD") && !mode.equalsIgnoreCase("EXPRESS") ) {
            throw new IllegalArgumentException("Неверный формат доставки");
        }

        //перевод из строки
        DeliveryMode deliveryMode = DeliveryMode.valueOf(mode);

        int amountN = Integer.parseInt(amount);
        int distanceN = Integer.parseInt(distance);
        int houseN = Integer.parseInt(house);

        boolean isExpress  = deliveryMode == DeliveryMode.EXPRESS;

        DeliveryOrder order = new DeliveryOrder(amountN, distanceN, isExpress);
        DeliveryAddress address = new DeliveryAddress(city, street, houseN);

        return new OrderDraft(order, address, deliveryMode);

    }

    public static void main(String[] args) {
        String line = "10;5;EXPRESS;Москва;Тверская;12";

        OrderDraft result = parse(line);
        System.out.println("Данные валидного заказа: " + "\nСумма заказа: " + result.getOrder().getAmount() + " Расстояние: " + result.getOrder().getDistanceKm() + " Доставка: " + result.getOrder().isExpress());
        System.out.println("Данные адреса: " + "\nГород: " + result.getAddress().getCity() + " Улица: " + result.getAddress().getStreet() + " Дом: " + result.getAddress().getHouse());
        System.out.println("Формат доставки: " + result.getMode());
    }
}
