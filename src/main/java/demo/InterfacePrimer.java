package demo;

public interface InterfacePrimer {
    default String defaultMethod() {
        return "Объект типа String по умолчанию";
    }
}
