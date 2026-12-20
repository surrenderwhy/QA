import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class OrderLineParserTest {
    @Test
    void test_1() { //проверка на нул
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
            OrderLineParser.parse(null);
        });
        assertEquals("Строка не может быть null или пустой", exception.getMessage());
    }
    @Test
    void test_2() {//проверка на ввод 5 полей
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
            OrderLineParser.parse("10;5;EXPRESS;Москва;Тверская");
        });
        assertEquals("Неверное количество полей: ожидается 6", exception.getMessage());
    }
    @Test
    void test_3() {//проверка на ввод пустого поля в конце
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
            OrderLineParser.parse("10;5;EXPRESS;Москва;Тверская; ");
        });
        assertEquals("Поле ну может быть пустым", exception.getMessage());
    }
    @Test
    void test_4() {//номер дома буквами
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
            OrderLineParser.parse("10;5;EXPRESS;Москва;Тверская; двенадцать");
        });
        assertEquals("Неверный формат данных у числового значения", exception.getMessage());
    }
    @Test
    void test_5() {//экспресс на русском неверная константа
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
            OrderLineParser.parse("10;5;экспресс;Москва;Тверская;12");
        });
        assertEquals("Неверный формат доставки", exception.getMessage());
    }
    @Test
    void test_6() {//10.10 это дабл а не инт
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
            OrderLineParser.parse("10.10;5;EXPRESS;Москва;Тверская;12");
        });
        assertEquals("Неверный формат данных у числового значения", exception.getMessage());
    }
    @Test
    void test_7() {//проверка лишний разделитель - делает лишнее поле
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
            OrderLineParser.parse("10;5;EXPRESS;Москва;Тверская; 12;");
        });
        assertEquals("Неверное количество полей: ожидается 6", exception.getMessage());
    }
    @Test
    void test_8() {//валидно
        String line = "        10;5;EXPRESS;Москва;Тверская;12              ";
        OrderDraft result = OrderLineParser.parse(line);

        assertEquals(10, result.getOrder().getAmount());
        assertEquals(5, result.getOrder().getDistanceKm());
        assertTrue(result.getOrder().isExpress());
        assertEquals("Москва", result.getAddress().getCity());
        assertEquals("Тверская", result.getAddress().getStreet());
        assertEquals(12, result.getAddress().getHouse());
        assertEquals(DeliveryMode.EXPRESS, result.getMode());
    }
    @Test
    void test_9() {//проверка на ввод пустого поля в середине строки
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
            OrderLineParser.parse("10;5; ;Москва;Тверская;12");
        });
        assertEquals("Поле ну может быть пустым", exception.getMessage());
    }
    @Test
    void test_10() {//сумма заказа буквами
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
            OrderLineParser.parse("десять;5;EXPRESS;Москва;Тверская;12");
        });
        assertEquals("Неверный формат данных у числового значения", exception.getMessage());
    }
}
