package SiACODE_Task_2;

import java.math.BigDecimal;

/**
 * Демонстрация работы с реестром заготовок.
 */
public class Main {

    public static void main(String[] args) {
        OrderFixtureRegistry registry = new OrderFixtureRegistry();
        DemoFixtures.registerAll(registry);

        System.out.println("Доступные заготовки: " + registry.names());
        System.out.println();

        Order deliveryCopy = registry.create(DemoFixtures.DELIVERY);
        deliveryCopy.setNumber("ORD-TEST-777");
        deliveryCopy.getCustomer().setFullName("Тестовый Клиент");
        deliveryCopy.getItems().get(0).setQuantity(10);
        deliveryCopy.getDeliveryDetails().setAddress("г. Тестовый, ул. Пробная, д. 1");

        System.out.println("Изменённая копия:");
        System.out.println(deliveryCopy.describe());

        System.out.println("Повторно взятая заготовка не изменилась:");
        System.out.println(registry.create(DemoFixtures.DELIVERY).describe());

        // Новая заготовка добавляется снаружи, код реестра при этом не меняется.
        Order promo = new Order(
                "ORD-PROMO-004",
                new Customer("Ольга Кузнецова", "+7 900 400-40-40"),
                DeliveryType.PICKUP,
                OrderStatus.NEW
        );
        promo.addItem(
                new Product("SKU-400", "Промо-набор", new BigDecimal("990.00")),
                1,
                new BigDecimal("990.00")
        );
        registry.register("promo", promo);

        System.out.println("После внешней регистрации: " + registry.names());
        System.out.println(registry.create("promo").describe());
    }
}
