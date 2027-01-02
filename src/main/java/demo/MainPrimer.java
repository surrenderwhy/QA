package demo;

public class MainPrimer {
    public static void main(String[] args) {
        for (EnumPrimer coffeeSize : EnumPrimer.values()) {
            System.out.println(coffeeSize + " " + coffeeSize.getMl());
        }

        InterfacePrimer obj1 = new InterfacePrimer2();
        System.out.println(obj1.defaultMethod());
    }
}
