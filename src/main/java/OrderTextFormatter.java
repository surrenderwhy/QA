public class OrderTextFormatter {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();

        sb.append("   Привет, ");
        sb.append("меня зовут Айман.");
        sb.append("\nЯ из России,");
        sb.append(" из города Саратов.");
        sb.append("\nОн основан в ").append(12);
        sb.append("го июля в ").append(1590).append(" году.     ");
        System.out.println(sb);

        // trim() и replace() без сохранения результата
        String result1 = sb.toString();

        result1.trim(); // результат выброшен
        result1.replace("Привет", "HELLO"); // результат выброшен

        System.out.println("\nПосле trim() и replace() БЕЗ сохранения\n" + result1); // без изменений

        // trim() и replace() с сохранением результата
        String result2 = result1.toString().trim().replace("Привет", "HELLO"); // результат сохранен
        System.out.println("\nПосле trim() и replace() С сохранением\n" + result2); // изменения применины
    }
}
