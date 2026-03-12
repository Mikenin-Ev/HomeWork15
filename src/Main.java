//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Product p1 = new Product(1, "Ноутбук", 50000, "Электроника");
        Product p2 = new Product(3, "Смартфон", 30000, "Электроника");
        Product p3 = new Product(1, "Ноутбук", 50000, "Электроника");
        Product p4 = new Product(1, "Ноутбук", 50000, "Бытовая техника");

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println(p4);

        System.out.println("p1 = p2: " + p1.equals(p2));
        System.out.println("p1 = p3: " + p1.equals(p3));
        System.out.println("p1 = p4: " + p1.equals(p4));

        Product[] basket1 = {
                new Product(1, "Ноутбук", 50000, "Электроника"),
                new Product(2, "Мышь", 1000, "Электроника")
        };
        Product[] basket2 = {
                new Product(1, "Ноутбук", 50000, "Электроника"),
                new Product(2, "Мышь", 1000, "Электроника")
        };
        Product[] basket3 = {
                new Product(3, "Клавиатура", 2000, "Электроника"),
                new Product(4, "Наушники", 1500, "Электроника")
        };

        Order order1 = new Order("Иван", basket1);
        Order order2 = new Order("Иван", basket2);
        Order order3 = new Order("Петр", basket3);

        System.out.println(order1);
        System.out.println(order2);
        System.out.println(order3);

        System.out.println("order1 = order2: " + order1.equals(order2));
        System.out.println("order1 = order3: " + order1.equals(order3));
    }
}