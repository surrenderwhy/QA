import java.util.regex.Pattern;

public class OrderLineParser { // Объявление публичного класса OrderLineParser — парсер строки заказа
    public static OrderDraft parse (String line) { // Публичный статический метод parse, принимает строку и возвращает объект OrderDraft
        return parse(line, ";");
    }

    public static OrderDraft parse (String line, String delimiter) {
        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException("Строка не может быть null или пустой");
        }
        if (delimiter == null || line.isBlank()) {
            throw new IllegalArgumentException("Разделитель не может быть null или пустой строкой");
        }
        line = line.strip();  // Удаляем пробелы в начале и конце строки (strip() — современная замена trim())
        String[] arrayline = line.split(delimiter , -1 ); // Второй аргумент -1 сохраняет пустые строки в конце (важно для валидации)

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
            throw new IllegalArgumentException("Поле не может быть пустым");
        }
        if (!amount.matches("\\d+") || !distance.matches("\\d+") || !house.matches("\\d+")) {
            throw new IllegalArgumentException("Неверный формат данных у числового значения");
        }
        if (!mode.equalsIgnoreCase("STANDARD") && !mode.equalsIgnoreCase("EXPRESS") ) {
            throw new IllegalArgumentException("Неверный формат доставки");
        }
        // преобразуем строку в значение перечисления (enum) DeliveryMode
        //перевод из строки
        DeliveryMode deliveryMode = DeliveryMode.valueOf(mode);
        // Преобразуем строку amount в целое число int

        int amountN = Integer.parseInt(amount);
        int distanceN = Integer.parseInt(distance);
        int houseN = Integer.parseInt(house);

        // Определяем булев флаг: является ли доставка экспресс-доставкой
        boolean isExpress  = deliveryMode == DeliveryMode.EXPRESS;

        DeliveryOrder order = new DeliveryOrder(amountN, distanceN, isExpress);
        DeliveryAddress address = new DeliveryAddress(city, street, houseN);
        // Возвращаем итоговый объект OrderDraft, объединяющий заказ, адрес и режим доставки
        return new OrderDraft(order, address, deliveryMode);
    }

        public static void main(String[] args) {
        String line = "10;5;EXPRESS;Москва;Тверская;12";
        String delimiter = ";";
        String regex  = Pattern.quote(delimiter);

        System.out.println(regex);

        OrderDraft result = parse(line);
        System.out.println("Данные валидного заказа со стандартным regex: " + "\nСумма заказа: " + result.getOrder().getAmount() + " Расстояние: " + result.getOrder().getDistanceKm() + " Доставка: " + result.getOrder().isExpress());
        System.out.println("Данные адреса: " + "\nГород: " + result.getAddress().getCity() + " Улица: " + result.getAddress().getStreet() + " Дом: " + result.getAddress().getHouse());
        System.out.println("Формат доставки: " + result.getMode());

        OrderDraft result1 = parse(line, Pattern.quote(delimiter));
        System.out.println("\nДанные валидного заказа с разделителем delimiter: " + "\nСумма заказа: " + result1.getOrder().getAmount() + " Расстояние: " + result1.getOrder().getDistanceKm() + " Доставка: " + result1.getOrder().isExpress());
        System.out.println("Данные адреса: " + "\nГород: " + result1.getAddress().getCity() + " Улица: " + result1.getAddress().getStreet() + " Дом: " + result1.getAddress().getHouse());
        System.out.println("Формат доставки: " + result1.getMode());
    }
}
