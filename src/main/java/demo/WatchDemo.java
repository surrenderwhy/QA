package demo;
public class WatchDemo {
    private static int count = 0;
    String color = "none";

    public WatchDemo(String color) {
        this.color = color;
        count++;
    }

    public static int getCount() {
        return count;
    }

    // задание на инииализацию стат блоков
    static {
        System.out.println("1. static-блок Parent");
    }

    {
        System.out.println("2. блок экземпляра Parent");
    }

    WatchDemo() {
        System.out.println("3. конструктор Parent");
    }


    @Override
    public String toString() {
        return "\nКонструктор: " + "цвет: " + color  + ", счетчик: " + count  ;
    }

    // задание на record и расширение контрактов
    record OrderSummary(int paid, int free, int errors) {
        OrderSummary {
            if (paid < 0 || free < 0 || errors < 0)
                throw new IllegalArgumentException("Только неотрицательные");
        }
    }

    public static void main(String[] args) {
        WatchDemo watchDemo = new WatchDemo();
        System.out.println(watchDemo);

        OrderSummary a = new OrderSummary(10, 5, 0);   // ок
        OrderSummary b = new OrderSummary(10, 5, 0);
        System.out.println("\n" + a);
        System.out.println( b);
        System.out.println("Равны? " + a.equals(b));
    }







}
