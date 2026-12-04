import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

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
    void test_5() {
        DeliveryAddress address = new DeliveryAddress("  Москва  ", "  Ленина  ", 5);
        assertEquals("Москва", address.getCity());
        assertEquals("Ленина", address.getStreet());
        assertEquals(5, address.getHouse());
    }

    @Test
    void test_6() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
            new DeliveryAddress(" ", "Ленина", 5);
        });
        assertEquals("Параметр ГОРОД не может быть пустым", exception.getMessage());
    }

    @Test
    void test_7() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
            new DeliveryAddress("Москва", " ", 5);
        });
        assertEquals("Параметр УЛИЦА не может быть пустым", exception.getMessage());
    }

}
