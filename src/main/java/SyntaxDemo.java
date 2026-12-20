public class SyntaxDemo {
    public static int varargs (int... array) {
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            sum += array[i];
        }
        return sum;
    }

    static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Факториал не определён для отрицательных чисел: " + n);
        }
        if (n <= 1) {          // базовый случай: 0! = 1 и 1! = 1
            return 1;
        }
        return n * factorial(n - 1); // рекурсивный случай
    }

    static int summ(int m) {
        if (m <= 0) {          // базовый случай
            return 0;
        }
        return m + summ(m - 1); // рекурсивный шаг
    }

    static int sum(int y) {
        if (y <= 0) {          // базовый случай
            return 0;
        }
        return y + sum(y - 1); // рекурсивный шаг
    }

    // switch по DeliveryMode
    public static void main(String[] args) {
        DeliveryMode mode = DeliveryMode.STANDARD;
        switch (mode) {
            case STANDARD:
                System.out.println("switch: Стандартная доставка");
                break;
            case EXPRESS:
                System.out.println("switch: Доставка EXPRESS");
                break;
        }
//тернарный выбор подписи
        String label = mode == DeliveryMode.STANDARD ? "\nТернарный выбор подписи: Стандартная доставка" : "Тернарный выбор подписи: Доставка EXPRESS";
        System.out.println(label);
//do-while
        int n = 3;
        do {
            System.out.println("do-while: " + n--);
        } while (n > 0);
//varargs-сумма
        System.out.println("\nVarargs-сумма: " + varargs(1, 2, 50, 10));
//рекурсивную сумму 1..n с базовым случаем
        int m = 4;
        System.out.println("\nРекурсивную сумму 1..n с базовым случаем: " + summ(m));
        int y = 0;
        System.out.println("\nРекурсивную сумму 1..n с граничным случаем: " + sum(y));

    }

}
