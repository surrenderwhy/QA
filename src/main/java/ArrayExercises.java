import java.util.Arrays;

public class ArrayExercises {

    public static int[] ArrayEx (int[] ArraySum) {
        if (ArraySum == null || ArraySum.length == 0) {
            throw new IllegalArgumentException("Массив сумм не должен быть null или пустым");
        }

        int count = 0; // счётчик неотрицательных элементов
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < ArraySum.length; i++) { // цикл по индексам от 0 до length-1
            if (ArraySum[i] < 0) { // Отрицательные элементы пропускаем
                continue; // пропускаем оставшуюся часть тела цикла и идём к следующей итерации
            }
            if (ArraySum[i] >= 0) {
                count++;
            }
            if (ArraySum[i] < min) { // если текущий элемент меньше минимума
                min = ArraySum[i]; // обновляем минимум
            }
            if (ArraySum[i] > max) { // если текущий элемент больше максимума
                max = ArraySum[i]; // обновляем максимум
            }

        }
        if (count == 0) { // Если неотрицательных элементов не было — возвращаем нули
            return new int[]{0, 0, 0};
        }
        return new int[]{count, max, min}; // возвращаем {количество, максимум, минимум}
    }

    public static int[] FoundSum(int[] ArraySum, int foundsummer) {
        if (ArraySum == null || ArraySum.length == 0) {
            throw new IllegalArgumentException("Массив сумм не должен быть null или пустым");
        }

        int index = -1; // индекс из линейного поиска; -1 = не найдено
        for (int i = 0; i < ArraySum.length; i++) { // линейный поиск по оригинальному массиву
            if (ArraySum[i] == foundsummer) { // если элемент совпал с искомым
                index = i; // запоминаем индекс
                break;
            }
        }

        int[] ArrayCopy = new int[ArraySum.length]; // создаём новый массив той же длины
        System.arraycopy(ArraySum, 0, ArrayCopy, 0, ArraySum.length); // копируем элементы
        Arrays.sort(ArrayCopy);

        return new int[]{index, Arrays.binarySearch(ArrayCopy, foundsummer)}; // {индекс_линейный, индекс_бинарный_в_копии}
    }

    public static int[] ArraySumRow (int[][] ArraySumTwoD) {
        if (ArraySumTwoD == null || ArraySumTwoD.length == 0) {
            throw new IllegalArgumentException("Массив не должен быть null или пустым");
        }
        int[] rowSums = new int[ArraySumTwoD.length]; // результат: длина = количество строк
        for (int i = 0; i < ArraySumTwoD.length; i++) { // внешний цикл по строкам (i — номер строки)
            for (int j = 0; j < ArraySumTwoD[i].length; j++) { // внутренний цикл по элементам строки i (j — номер элемента)
                rowSums[i] += ArraySumTwoD[i][j]; // прибавляем элемент к сумме строки i
            }
        }
        return rowSums;
    }

    public static void main(String[] args) {
        DeliveryOrder order1 = new DeliveryOrder(2999, 10, true);
        DeliveryOrder order2 = new DeliveryOrder(3000, 100, true);
        DeliveryOrder order3 = new DeliveryOrder(0, 21, true);

        int[] ArraySum = {order1.getAmount(), order2.getAmount(), order3.getAmount()};
        int[] result = ArrayEx(ArraySum);
        System.out.println("Количесвто валидных сумм: " + result[0]);
        System.out.println("Максимальная сумма: " + result[1]);
        System.out.println("Минимальная сумма: " + result[2]);

        int foundsummer = 0;
        int[] foundResult = FoundSum(ArraySum, foundsummer);

        System.out.println("Индекс найденной суммы по бинарному поиску : " + foundResult[0]);
        System.out.println("Индекс найденной суммы по бинарному поиску : " + foundResult[1]);

        System.out.println("Оригинальный массив (сортировка не изменила его) : " + (java.util.Arrays.toString(ArraySum)));

        int[][] ArraySumTwoD = {
                {0, 1, 2, 3}, // день 1
                {4, 5, 6, 7}, // день 2
                {8, 9, 10, 11}, // день 3
                {12, 13, 14, 15} // день 4
        };

        System.out.println("Сумма каждой строки массиива : " + java.util.Arrays.toString(ArraySumRow(ArraySumTwoD)));

        int[][] ArraySumCopy = new int[ArraySumTwoD.length][];
        System.arraycopy(ArraySumTwoD, 0, ArraySumCopy, 0, ArraySumTwoD.length);
        System.out.println("\nКопирование внешнего массива : " + (Arrays.deepToString(ArraySumCopy)));

        int[] row1 = ArraySumTwoD[0].clone();
        System.out.println("Копирование первой строки : " + Arrays.toString(row1));

        int[] row2 = ArraySumTwoD[1].clone();
        System.out.println("Копирование второй строки : " + Arrays.toString(row2));

        int[] row3 = ArraySumTwoD[2].clone();
        System.out.println("Копирование третьей строки : " + Arrays.toString(row3));

        int[] row4 = ArraySumTwoD[3].clone();
        System.out.println("Копирование четвертой строки : " + Arrays.toString(row4));

        row4[1] = 100;
        row4[2] = 100;

        ArraySumCopy[0][0] = 777;
        System.out.println("\nПосле изменения 1 элемента строки и столбца в копии: " + Arrays.deepToString(ArraySumCopy));
        System.out.println("Оригинал ArraySumTwoD стал: " + Arrays.deepToString(ArraySumTwoD));
// получается после изменении в копии, элемент меняется и в оригинале, так как по сути переменная массива копии это просто ссылка на массив оригинала

        System.out.println("\nПосле изменения 1 и 2 элемента (по индексу) 4ой строки в копии: " + Arrays.toString(row4));
        System.out.println("Оригинал ArraySumTwoD стал: " + Arrays.deepToString(ArraySumTwoD));
    }
}
