import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class ArrayExercisesTest {
    @Test
    void test_1() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
            ArrayExercises.ArrayEx(null);
        });
        assertEquals("Массив сумм не должен быть null или пустым", exception.getMessage());
    }
    @Test
    void test_2() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
            ArrayExercises.ArraySumRow(null);
        });
        assertEquals("Массив не должен быть null или пустым", exception.getMessage());
    }
    @Test
    void test_3() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,  () -> {
            ArrayExercises.FoundSum(null, 1);
        });
        assertEquals("Массив сумм не должен быть null или пустым", exception.getMessage());
    }
    @Test
    void test_4() {//вывод количества валидных сумм, мак и мин суммы
        DeliveryOrder order1 = new DeliveryOrder(1200, 10, true);
        DeliveryOrder order2 = new DeliveryOrder(3400, 100, true);

        int[] ArraySum = {order1.getAmount(), order2.getAmount()};
        int[] result = ArrayExercises.ArrayEx(ArraySum);
        assertArrayEquals(result, new int[]{2, 3400, 1200});
    }
    @Test
    void test_5() {
        DeliveryOrder order1 = new DeliveryOrder(2999, 10, true);
        DeliveryOrder order2 = new DeliveryOrder(3000, 100, true);
        DeliveryOrder order3 = new DeliveryOrder(0, 21, true);

        int foundsummer = 0;
        int[] ArraySum = {order1.getAmount(), order2.getAmount(), order3.getAmount()};
        int[] foundResult = ArrayExercises.FoundSum(ArraySum, foundsummer);
        //массив резуьтата линейного и бинарного поиска , вывод в массиве порядок элемента (индекс)
        assertArrayEquals(foundResult, new int[]{2, 0});
    }
    @Test
    void test_6() {//сравнение оригинала и копии массива
        DeliveryOrder order1 = new DeliveryOrder(2999, 10, true);
        DeliveryOrder order2 = new DeliveryOrder(3000, 100, true);
        DeliveryOrder order3 = new DeliveryOrder(0, 21, true);

        int[] ArraySum = {order1.getAmount(), order2.getAmount(), order3.getAmount()};

        int[] foundResult = ArrayExercises.FoundSum(ArraySum, 0);
        assertEquals(2, foundResult[0]); // линейный поиск: 0 на позиции 2 в {2999, 3000, 0}
        assertEquals(0, foundResult[1]);

        int[] ArrayCopy = new int[ArraySum.length];
        System.arraycopy(ArraySum, 0, ArrayCopy, 0, ArraySum.length);
        Arrays.sort(ArrayCopy);
        assertEquals(0, Arrays.binarySearch(ArrayCopy, 0));
    }
    @Test
    void test_7() {//проверка на сравнение суммы каждой строки массива с массивом результата
        int[][] ArraySumTwoD = {
                {0, 1, 2, 3}, // день 1
                {4, 5, 6, 7}, // день 2
                {8, 9, 10, 11}, // день 3
                {12, 13, 14, 15} // день 4
        };
        assertArrayEquals(ArrayExercises.ArraySumRow(ArraySumTwoD), new int[]{6, 22, 38, 54});
    }
    @Test
    void test_8() {//справнение строки под индексом 0 оригинала и копии массива
        int[][] ArraySumTwoD = {
                {0, 1, 2, 3}, // день 1
                {4, 5, 6, 7}, // день 2
                {8, 9, 10, 11}, // день 3
                {12, 13, 14, 15} // день 4
        };
        int[] row1 = ArraySumTwoD[0].clone();
        assertArrayEquals(row1, ArraySumTwoD[0]);
    }
    @Test
    void test_9() {//сравнение оригинала и копии массива
        int[][] ArraySumTwoD = {
                {0, 1, 2, 3}, // день 1
                {4, 5, 6, 7}, // день 2
                {8, 9, 10, 11}, // день 3
                {12, 13, 14, 15} // день 4
        };
        int[][] ArraySumCopy = new int[ArraySumTwoD.length][];
        System.arraycopy(ArraySumTwoD, 0, ArraySumCopy, 0, ArraySumTwoD.length);
        assertArrayEquals(ArraySumCopy, ArraySumTwoD);
    }
    @Test
    void test_10() { //сравнение массивов после изменения элемента в копии массива
        int[][] ArraySumTwoD = {
                {0, 1, 2, 3}, // день 1
                {4, 5, 6, 7}, // день 2
                {8, 9, 10, 11}, // день 3
                {12, 13, 14, 15} // день 4
        };
        int[][] ArraySumCopy = new int[ArraySumTwoD.length][];
        System.arraycopy(ArraySumTwoD, 0, ArraySumCopy, 0, ArraySumTwoD.length);
        ArraySumCopy[0][0] = 777;
        assertArrayEquals(ArraySumCopy, ArraySumTwoD);
    }
    @Test
    void test_11() {
        int[] array = new int[] {-7,5,9}; // положительный минимум без нуля и пропуск отрицательных
        int[] result = ArrayExercises.ArrayEx(array);
        assertEquals(5, result[2]);
    }
    @Test
    void test_12() { // отсутствующее значение: линейный -1, бинарный любой отрицательный
        int[] array = new int[] {2999, 3000, 0};
        int[] foundResult = ArrayExercises.FoundSum(array, 25);

        assertEquals(-1, foundResult[0]);      // линейный поиск не найдено
        assertTrue(foundResult[1] < 0);        // бинарный тоже не найдено
    }

    @Test
    void test_13() { // сохранность входа: сортировка шла в копии, оригинал не изменился
        int[] array = new int[] {5, 1, 9, 3};
        int[] before = array.clone();

        int[] foundResult = ArrayExercises.FoundSum(array, 9);
        assertEquals(2, foundResult[0]); // линейный 9 на позиции 2

        assertArrayEquals(before, array); // оригинал цел
        assertFalse(Arrays.equals(array, new int[] {1, 3, 5, 9})); // и не отсортирован
    }

}
