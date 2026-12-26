import java.util.Arrays;
import java.util.Objects;

public final class DeliveryAddress {
    //создаю поля final — значения задаются один раз в конструкторе и больше не меняются
    private final String city;
    private final String street;
    private final int house;

    //Проверяй в порядке city → street → house
    //конструктор с параметрами
    public DeliveryAddress (String city,String street,int house) {
        //проверка полей на пробелы и пустые строки
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("Параметр ГОРОД не может быть пустым");
        }
        if (street == null || street.isBlank()) {
            throw new IllegalArgumentException("Параметр УЛИЦА не может быть пустым");
        }
        if (house <= 0) {
            throw new IllegalArgumentException("Номер дома не может быть отрицательным или равным нулю");
        }
        //с помощью зис ссылаюсь на приватные поля и с помощью трим убриаю пробелы в строках
        this.city = city.trim();
        this.street = street.trim();
        this.house = house;
    }
    // Возвращают значения приватных полей (доступ только на чтение)
    public String getCity(){
        return city;
    }
    public String getStreet(){
        return street;
    }
    public int getHouse(){
        return house;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {      // 1. Тот же самый объект (та же ссылка) → сразу true
            return true;
        }
        if (o == null || getClass() != o.getClass()) {   // 2. null или объект другого класса → false
            return false;
        }
        DeliveryAddress deliveryAddress = (DeliveryAddress) o;   // 3. приведение типа
        return house == deliveryAddress.house      // 4. Сравнение всех значимых полей:
                //    примитив int — через ==, строки — через Objects.equals (устойчиво к null)
                && Objects.equals(city, deliveryAddress.city)
                && Objects.equals(street, deliveryAddress.street);
    }

    @Override
    public int hashCode() {
        return Objects.hash(city, street, house);
    }
    // Строковое представление объекта для вывода (например, через System.out.println)
    @Override
    public String toString() {
        return "Данные адреса: \n" + "Город: " + city  + ", Улица: " + street   + ", Дом: " + house ;
    }

    public static void main(String[] args) {
        DeliveryAddress deliveryAddress = new DeliveryAddress("Saratov", "Chapaeva", 45);

        DeliveryAddress deliveryAddress1= new DeliveryAddress("Saratov", "Chapaeva", 45);
        DeliveryAddress deliveryAddress2= new DeliveryAddress("Москва", "Ленина", 21);
        DeliveryAddress deliveryAddress3= null;
        DeliveryOrder deliveryOrder = new DeliveryOrder(2999, 21, true);

        System.out.println(deliveryAddress);
        System.out.println("\nСравнение через c deliveryAddress1 == : " + (deliveryAddress == deliveryAddress1));      // false - разные объекты
        System.out.println("Сравнение через c deliveryAddress1 .equals() : " + deliveryAddress.equals(deliveryAddress1)); // true  - одинаковые символы

        System.out.println("\n"+ deliveryAddress1);
        System.out.println("\nХэш-код deliveryAddress: " + deliveryAddress.hashCode()); // хэш одинаковый, объекты равны через equals
        System.out.println("Сравнение хэш-кодов: " + (deliveryAddress.hashCode() == deliveryAddress1.hashCode()));

        System.out.println("\n"+ deliveryAddress2);
        System.out.println("\nСравнение c deliveryAddress2 через  == : " + (deliveryAddress == deliveryAddress2));      // false - разные объекты
        System.out.println("Сравнение c deliveryAddress2 через .equals() : " + deliveryAddress.equals(deliveryAddress2)); // false - разные символы

        System.out.println("\nХэш-код deliveryAddress2: " + deliveryAddress2.hashCode()); // хэш не одинаковый, объекты не равны через equals
        System.out.println("Сравнение хэш-кодов: " + (deliveryAddress.hashCode() == deliveryAddress2.hashCode()));

        System.out.println("\n"+ deliveryAddress3);
        System.out.println("Сравнение c deliveryAddress3 (null) через  == : " + (deliveryAddress == deliveryAddress3));      // false - deliveryAddress3 = null
        System.out.println("Сравнение c deliveryAddress3 (null) через  .equals() : " + deliveryAddress.equals(deliveryAddress3)); // false - deliveryAddress3 = null

        String orderStr = String.format("\nОбъект другого класса DeliveryOrder{amount=%d, distanceKm=%d, express=%b}",
                deliveryOrder.getAmount(), deliveryOrder.getDistanceKm(), deliveryOrder.isExpress());
        System.out.println(orderStr);
        System.out.println("Сравнение c deliveryOrder через  == : " + (deliveryAddress == (Object) deliveryOrder));      // == сравнивает ссылки: false — это два разных объекта
        System.out.println("Сравнение c deliveryOrder через  .equals() : " + deliveryAddress.equals(deliveryOrder)); // false — другой класс (getClass() != o.getClass())
    }
}
