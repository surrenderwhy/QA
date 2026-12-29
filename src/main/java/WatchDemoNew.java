import demo.WatchDemo;

public class WatchDemoNew {
    public static void main(String[] args) {
        WatchDemo ball1 = new WatchDemo("красный");  // ок: конструктор public
        WatchDemo ball2 = new WatchDemo("голубой");  // ок: конструктор public
        System.out.println("Количество созданных объектов: "
                + WatchDemo.getCount()); // ок: метод public

        // System.out.println(WatchDemo.count); 'count' has private access in 'demo.WatchDemo'
        // System.out.println(ball1.color); 'color' is not public in 'demo.WatchDemo'. Cannot be accessed from outside package
    }
}
