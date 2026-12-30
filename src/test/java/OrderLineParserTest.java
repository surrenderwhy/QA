import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.regex.Pattern;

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
        assertEquals("Поле не может быть пустым", exception.getMessage());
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
        assertEquals("Поле не может быть пустым", exception.getMessage());
    }
    @Test
    void test_10() {//сумма заказа буквами
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
            OrderLineParser.parse("десять;5;EXPRESS;Москва;Тверская;12");
        });
        assertEquals("Неверный формат данных у числового значения", exception.getMessage());
    }
    @Test
    void test_11() {//валидно с разным регистром у экспресс
        String line = "        10;5;eXpress;Москва;Тверская;12              ";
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
    void test_12() {//валидно
        String line = "10;5;EXPRESS;Москва;Тверская;12";

        OrderDraft result = OrderLineParser.parse(line);
        OrderDraft result1 = OrderLineParser.parse(line, ";");

        assertEquals(10, result.getOrder().getAmount());
        assertEquals(5, result.getOrder().getDistanceKm());
        assertTrue(result.getOrder().isExpress());
        assertEquals("Москва", result.getAddress().getCity());
        assertEquals("Тверская", result.getAddress().getStreet());
        assertEquals(12, result.getAddress().getHouse());
        assertEquals(DeliveryMode.EXPRESS, result.getMode());

        assertEquals(10, result1.getOrder().getAmount());
        assertEquals(5, result1.getOrder().getDistanceKm());
        assertTrue(result1.getOrder().isExpress());
        assertEquals("Москва", result1.getAddress().getCity());
        assertEquals("Тверская", result1.getAddress().getStreet());
        assertEquals(12, result1.getAddress().getHouse());
        assertEquals(DeliveryMode.EXPRESS, result1.getMode());
    }
    @Test
    void test_13() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
            OrderLineParser.parse("10;5;EXPRESS;Москва;Тверская;12", null);
        });
        assertEquals("Разделитель не может быть null или пустой строкой", exception.getMessage());
    }
    @Test
    void test_14() {//число вне диапозона инт
        NumberFormatException thrown = Assertions.assertThrows(NumberFormatException.class, () -> {
            OrderLineParser.parse("10000000000000000;5;EXPRESS;Москва;Тверская;12");
        }, "NumberFormatException was expected");
        Assertions.assertEquals("For input string: \"10000000000000000\"", thrown.getMessage());
    }
    @Test
    void test_15() {//проверка: код должен передавать обычный разделитель без самостоятельного экранирования
        String line = "10;5;EXPRESS;Москва;Тверская;12";

        OrderDraft result = OrderLineParser.parse(line, ";");

        assertEquals(10, result.getOrder().getAmount());
        assertEquals(5, result.getOrder().getDistanceKm());
        assertTrue(result.getOrder().isExpress());
        assertEquals("Москва", result.getAddress().getCity());
        assertEquals("Тверская", result.getAddress().getStreet());
        assertEquals(12, result.getAddress().getHouse());
        assertEquals(DeliveryMode.EXPRESS, result.getMode());
    }
    @Test
    void test_16() {//проверка: раздлитель по точке, если как рег выражение то разобьет по любому символу
        String line = "10.5.EXPRESS.Москва.Тверская.12";
//если бы не экранироавние разбил строку посимвольно
        OrderDraft result = OrderLineParser.parse(line, ".");

        assertEquals(10, result.getOrder().getAmount());
        assertEquals(5, result.getOrder().getDistanceKm());
        assertTrue(result.getOrder().isExpress());
        assertEquals("Москва", result.getAddress().getCity());
        assertEquals("Тверская", result.getAddress().getStreet());
        assertEquals(12, result.getAddress().getHouse());
        assertEquals(DeliveryMode.EXPRESS, result.getMode());
    }
    @Test
    void test_17()  { // пустой разделитель
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            OrderLineParser.parse("10;5;EXPRESS;Москва;Тверская;12", " ");
        });
        assertEquals("Разделитель не может быть null или пустой строкой", exception.getMessage());
    }
    @Test
    void test_18()  { // пустая строка
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            OrderLineParser.parse("10;5;EXPRESS;Москва;Тверская;12", "");
        });
        assertEquals("Разделитель не может быть null или пустой строкой", exception.getMessage());
    }
    @Test
    void test_19() {//проверка: раздлитель по |, если как рег выражение то разобьет по любому символу
        String line = "10|5|EXPRESS|Москва|Тверская|12";
//если бы не экранироавние разбил строку посимвольно
        OrderDraft result = OrderLineParser.parse(line, "|");

        assertEquals(10, result.getOrder().getAmount());
        assertEquals(5, result.getOrder().getDistanceKm());
        assertTrue(result.getOrder().isExpress());
        assertEquals("Москва", result.getAddress().getCity());
        assertEquals("Тверская", result.getAddress().getStreet());
        assertEquals(12, result.getAddress().getHouse());
        assertEquals(DeliveryMode.EXPRESS, result.getMode());
    }
}
