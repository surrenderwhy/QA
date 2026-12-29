import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DeliveryAddressTest {
    @Test
    void test_1() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
           new DeliveryAddress(null, "Ленина", 5);
        });
        assertEquals("Параметр ГОРОД не может быть пустым", exception.getMessage());
    }

    @Test
    void test_2() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
            new DeliveryAddress("Москва", null, 5);
        });
        assertEquals("Параметр УЛИЦА не может быть пустым", exception.getMessage());
    }

    @Test
    void test_3() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
            new DeliveryAddress("Москва", "Ленина", 0);
        });
        assertEquals("Номер дома не может быть отрицательным или равным нулю", exception.getMessage());
    }
    @Test
    void test_4() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
            new DeliveryAddress("Москва", "Ленина", -1);
        });
        assertEquals("Номер дома не может быть отрицательным или равным нулю", exception.getMessage());
    }

    @Test
    void test_5() { // trim(): пробелы по краям city и street обрезаются
        DeliveryAddress address = new DeliveryAddress("  Москва  ", "  Ленина  ", 5);
        assertEquals("Москва", address.getCity());
        assertEquals("Ленина", address.getStreet());
        assertEquals(5, address.getHouse());
    }

    @Test
    void test_6() { //  city = " " (пробельная строка) → isBlank() = true
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
            new DeliveryAddress(" ", "Ленина", 5);
        });
        assertEquals("Параметр ГОРОД не может быть пустым", exception.getMessage());
    }

    @Test
    void test_7() {  // street = " " (пробельная строка) → isBlank() = true
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
            new DeliveryAddress("Москва", " ", 5);
        });
        assertEquals("Параметр УЛИЦА не может быть пустым", exception.getMessage());
    }
    @Test
    void test_8() {  // Одинаковые поля, но разные объекты
        DeliveryAddress deliveryAddress = new DeliveryAddress("Saratov", "Chapaeva", 45);
        DeliveryAddress deliveryAddress1= new DeliveryAddress("Saratov", "Chapaeva", 45);
        assertEquals(false, deliveryAddress == deliveryAddress1);
        assertEquals(true, deliveryAddress.equals(deliveryAddress1));
        assertEquals(true, (deliveryAddress.hashCode() == deliveryAddress1.hashCode()));

    }
    @Test
    void test_9() {  // Полностью разные адреса
        DeliveryAddress deliveryAddress = new DeliveryAddress("Saratov", "Chapaeva", 45);
        DeliveryAddress deliveryAddress2= new DeliveryAddress("Москва", "Ленина", 21);
        assertEquals(false, deliveryAddress == deliveryAddress2);
        assertEquals(false, deliveryAddress.equals(deliveryAddress2));
        assertEquals(false, (deliveryAddress.hashCode() == deliveryAddress2.hashCode()));
    }
    @Test
    void test_10() { //  Сравнение с null
        DeliveryAddress deliveryAddress = new DeliveryAddress("Saratov", "Chapaeva", 45);
        DeliveryAddress deliveryAddress3= null;
        assertEquals(false, deliveryAddress == deliveryAddress3);
        assertEquals(false, deliveryAddress.equals(deliveryAddress3)); //хэш кода у нул нету
    }
    @Test
    void test_11() { //  Сравнение с объектом другого класса
        DeliveryAddress deliveryAddress = new DeliveryAddress("Saratov", "Chapaeva", 45);
        DeliveryOrder deliveryOrder = new DeliveryOrder(2999, 21, true);
        String orderStr = String.format("\nОбъект другого класса DeliveryOrder{amount=%d, distanceKm=%d, express=%b}",
                deliveryOrder.getAmount(), deliveryOrder.getDistanceKm(), deliveryOrder.isExpress());
        System.out.println(orderStr); // Демонстрационный вывод объекта DeliveryOrder через String.format (геттеры)
        // == с приведением к Object: компилируется (иначе incomparable types),
        // сравнивает ссылки → false (разные объекты)
        assertEquals(false, (deliveryAddress == (Object) deliveryOrder));
        assertEquals(false, deliveryAddress.equals(deliveryOrder)); //хэш кода у нул нету
    }
    @Test
    void test_12() {
        DeliveryAddress deliveryAddress = new DeliveryAddress("Saratov", "Chapaeva", 45);
        DeliveryAddress deliveryAddress1 = new DeliveryAddress("Москва", "Chapaeva", 45);
        assertEquals(false, deliveryAddress == deliveryAddress1);
        assertEquals(false, deliveryAddress.equals(deliveryAddress1));
        assertEquals(false, (deliveryAddress.hashCode() == deliveryAddress1.hashCode()));
    }
    @Test
    void test_13() {
        DeliveryAddress deliveryAddress = new DeliveryAddress("Saratov", "Chapaeva", 45);
        DeliveryAddress deliveryAddress1 = new DeliveryAddress("Saratov", "Ленина", 45);
        assertEquals(false, deliveryAddress == deliveryAddress1);
        assertEquals(false, deliveryAddress.equals(deliveryAddress1));
        assertEquals(false, (deliveryAddress.hashCode() == deliveryAddress1.hashCode()));
    }
    @Test
    void test_14() {
        DeliveryAddress deliveryAddress = new DeliveryAddress("Saratov", "Chapaeva", 45);
        DeliveryAddress deliveryAddress1 = new DeliveryAddress("Saratov", "Chapaeva", 50);
        assertEquals(false, deliveryAddress == deliveryAddress1);
        assertEquals(false, deliveryAddress.equals(deliveryAddress1));
        assertEquals(false, (deliveryAddress.hashCode() == deliveryAddress1.hashCode()));
    }
}
