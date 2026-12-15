public final class DeliveryAddress {
    //создаю поля
    private final String city;
    private final String street;
    private final int house;

    //Проверяй в порядке city → street → house
    //конструктор с параметрами
    public DeliveryAddress (String city,String street,int house) {
        //проверка полей на пробелы и пустые строки
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("Параметр ГОРОД не может быть пустым");
        }
        if (street == null || street.isBlank()) {
            throw new IllegalArgumentException("Параметр УЛИЦА не может быть пустым");
        }
        if (house <= 0) {
            throw new IllegalArgumentException("Номер дома не может быть отрицательным или равным нулю");
        }
        //с помощью зис ссылаюсь на приватные поля и с помощью трим убриаю пробелы в строках
        this.city = city.trim();
        this.street = street.trim();
        this.house = house;
    }
    //с помощью геттеров возвращаю значения
    public String getCity(){
        return city;
    }
    public String getStreet(){
        return street;
    }
    public int getHouse(){
        return house;
    }

    public static void main(String[] args) {
        DeliveryAddress address1 = new DeliveryAddress("Saratov", "Chapaeva", 45);
        DeliveryAddress address2 = address1;

        System.out.println("Город Adress_1: " + address1.getCity() + "\nУлица: " + address1.getStreet() + "\nДом: " + address1.getHouse());
        System.out.println("\nГород Adress_2: " + address2.getCity() + "\nУлица: " + address2.getStreet() + "\nДом: " + address2.getHouse());
    }
}
