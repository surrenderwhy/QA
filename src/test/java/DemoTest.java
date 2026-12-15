import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DemoTest {
    @Test
    void test_1() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
            new DeliveryService(null) ;
        });
        assertEquals("Политика не должна быть null", exception.getMessage());
    }

    @Test
    void test_2() {
        // создаем валидную политику и сервис
        PricingPolicy courier = new CourierPricingPolicy();
        DeliveryService service = new DeliveryService(courier);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            service.calculate(null);
        });

        assertEquals("Заказ не должен быть null", exception.getMessage());
    }

    @Test
    void test_3() {
        DeliveryOrder order = new DeliveryOrder(10,10,true);

        PricingPolicy courier = new CourierPricingPolicy();
        DeliveryService courierService = new DeliveryService(courier);

        int result = courierService.calculate(order);
        assertEquals(450, result);
    }
//курьерская доставка
    @Test
    void test_4() {
        DeliveryOrder order = new DeliveryOrder(1000,21,false);

        PricingPolicy courier = new CourierPricingPolicy();

        DeliveryService courierService = new DeliveryService(courier);

        int result = courierService.calculate(order);
        assertEquals(400, result);
    }

    @Test
    void test_5() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new DeliveryOrder(-1, 21, false);
        });

        assertEquals("Сумма заказа не может быть отрицательной", exception.getMessage());
    }

    @Test
    void test_6() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new DeliveryOrder(3000, 0, false);
        });

        assertEquals("Расстояние должно быть от 1 до 100 км", exception.getMessage());
    }

    @Test
    void test_7() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new DeliveryOrder(-1, 0, false);
        });

        assertEquals("Сумма заказа не может быть отрицательной", exception.getMessage());
    }
//самовызов = 0
    @Test
    void test_8() {
        DeliveryOrder order = new DeliveryOrder(1000,21,false);

        PricingPolicy pickup = new PickupPricingPolicy();

        DeliveryService pickupService = new DeliveryService(pickup);

        int result = pickupService.calculate(order);
        assertEquals(0, result);
    }

    @Test
    void test_9() {
        PricingPolicy pickup = new PickupPricingPolicy();
        DeliveryService pickupService = new DeliveryService(pickup);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            pickupService.calculate(null);
        });

        assertEquals("Заказ не должен быть null", exception.getMessage());
    }

    @Test
    void test_10() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
            new DeliveryAddress (" ", "Chapaeva", 45) ;
        });
        assertEquals("Параметр ГОРОД не может быть пустым", exception.getMessage());
    }

    @Test
    void test_11() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
            new DeliveryAddress ("Saratov", " ", 45) ;
        });
        assertEquals("Параметр УЛИЦА не может быть пустым", exception.getMessage());
    }

    @Test
    void test_12() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
            new DeliveryAddress ("Saratov", "Chapaeva", -1) ;
        });
        assertEquals("Номер дома не может быть отрицательным или равным нулю", exception.getMessage());
    }

    @Test
    void test_13() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
            new DeliveryAddress ("Saratov", "Chapaeva", 0) ;
        });
        assertEquals("Номер дома не может быть отрицательным или равным нулю", exception.getMessage());
    }

    @Test
    void test_14() {
        DeliveryAddress address = new DeliveryAddress("Saratov  ", " Chapaeva ", 45);

        String actualCity = address.getCity();
        String actualStreet = address.getStreet();

        assertEquals("Saratov", actualCity);
        assertEquals("Chapaeva", actualStreet);
    }

    @Test
    void test_15() {
        PickupPricingPolicy pickup = new PickupPricingPolicy();
        assertEquals("pickup", pickup.getName());
    }

    @Test
    void test_16() {
        CourierPricingPolicy pickup = new CourierPricingPolicy();
        assertEquals("сourier", pickup.getName());
    }
}
