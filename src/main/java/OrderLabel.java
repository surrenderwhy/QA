import java.util.Objects;

public class OrderLabel {
    double width;
    double height;
    double depth;

    OrderLabel(double w, double h, double d) { // единственное место, где значения реально записываются в поля
        width = w;
        height = h;
        depth = d;
    }

    OrderLabel() { //вызов другого конструктора этого же класса
        this(1, 1, 1);   // конструктор по умолчанию (единичный)
    }

    OrderLabel(double len) { //все стороны равны
        this(len, len, len);
    }

    // Строковое представление объекта для вывода (например, через System.out.println)
    @Override
    public String toString() { // @Override здесь: Подменяет стандартный вывод (адрес в памяти) на твой текстовый формат
        return "\nШирина: " + width  + "\nДлина: " + height   + "\nВысота: " + depth ;
    }

    public static void main(String[] args) {
        OrderLabel orderLabel = new OrderLabel();
        OrderLabel orderLabel1 = new OrderLabel(5);
        OrderLabel orderLabel2 = new OrderLabel(1,2,3);

        System.out.println("Вывод конструктора по умолчанию: " + orderLabel);
        System.out.println("Вывод конструктора с одним параметром 5: " + orderLabel1);
        System.out.println("Вывод конструктора с тремя параметрами 1,2,3: " + orderLabel2);

    }
}