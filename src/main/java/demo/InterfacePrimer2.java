package demo;

public class InterfacePrimer2 implements InterfacePrimer {
    public static void main(String[] args) {
        InterfacePrimer2 result = new InterfacePrimer2();
        System.out.println(result.defaultMethod());
    }
}