import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.ResourceBundle;
import java.util.regex.Pattern;
import java.text.MessageFormat;
import java.util.Locale;

public class MoneyDemo {
    private static final Pattern house = Pattern.compile("(?!0+$)\\d+"); //(?!0+$) загуглила

    public static boolean test(String testString) {
        return house.matcher(testString).matches();
    }

    public static void main(String[] args) {
        //сумма 0.10 + 0.20 в double
        //System.out.println("Сумма 0.10 + 0.20 = " + BigDecimal.valueOf(0.10 + 0.20));
        System.out.println("Сумма 0.10 + 0.20 = " + new BigDecimal("0.10").add(new BigDecimal("0.20")));
        //12.5% от 1999.90 с явным округлением до двух знаков
        BigDecimal a = new BigDecimal("0.125");
        BigDecimal b = new BigDecimal("1999.90");
        // BigDecimal multiply = a.multiply(b);
        System.out.println("\n12.5% от 1999.90 = " + a.multiply(b).setScale(2, RoundingMode.HALF_UP));

        //Сравни BigDecimal 1.0 и 1.00 через equals и compareTo
        BigDecimal n = new BigDecimal("1.0");
        BigDecimal m = new BigDecimal("1.00");

        System.out.println("\nСравнение через equals: " + n.equals(m)); // для BigDecimal масштаб — часть значения
        // поэтому они считаются как разные объекты и не равны
        System.out.println("Сравнение через compareTo: " + n.compareTo(m)); // compareTo сравнивает только значение и возвращает отрицательное число,
        // 0 или положительное число — если первое число меньше, равно или больше второго.
        // следовательно тк 0 следовательно они равны

        System.out.println("\ntrue если формат значения дома положительный: " + test("12"));
        System.out.println("true если формат значения дома положительный: " + test("-1"));

        //length() возвращает число char, codePointCount(0, s.length()) — число кодовых точек
        String[] samples = { "\n😀"};   // "😀" = "\uD83D\uDE00"
        for (String s : samples) {
            System.out.println(s + ": length=" + s.length()
                    + ", codePoints=" + s.codePointCount(0, s.length()));
        }
        //текстовые блоки
        String s = """
        Hello
        World\
        """;
        System.out.println("\nВывод текстового блока: \n" + s);

        //обзор локализации
        Locale locale = Locale.forLanguageTag("ru-RU");
        ResourceBundle rb1 = ResourceBundle.getBundle("text", Locale.FRANCE);
        ResourceBundle rb2 = ResourceBundle.getBundle("text", Locale.ROOT);

        String buttonText1 = rb1.getString("label.button");
        String fieldLabel1 = rb1.getString("label.field");
        String welcomeMsg1 = rb1.getString("message.welcome");

        String buttonText2 = rb2.getString("label.button");
        String fieldLabel2 = rb2.getString("label.field");
        String welcomeMsg2 = rb2.getString("message.welcome");

        System.out.println("\nНа французском: " + buttonText1 + fieldLabel1 + welcomeMsg1);
        System.out.println("На русском: " + buttonText2 + fieldLabel2 + welcomeMsg2);

        MessageFormat mf1 = new MessageFormat(
                "Год {0}, сумма {1,number,currency}, доля {2,number,percent}, {3,number,integer}",
                Locale.forLanguageTag("ru-RU"));
        System.out.println("\nЧисла в русской системе: " + mf1.format(new Object[]{2026, 1234.5, 0.25, 7.6}));
        MessageFormat mf2 = new MessageFormat(
                "Год {0}, сумма {1,number,currency}, доля {2,number,percent}, {3,number,integer}",
                Locale.forLanguageTag("fr-FR"));
        System.out.println("Числа в французской системе: " + mf2.format(new Object[]{2026, 1234.5, 0.25, 7.6}));


    }
}
