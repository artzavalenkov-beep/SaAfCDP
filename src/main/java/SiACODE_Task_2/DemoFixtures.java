package SiACODE_Task_2;

import java.math.BigDecimal;

/**
 * Набор демонстрационных заготовок заказов.
 *
 * Все заготовки регистрируются снаружи - сам реестр менять не нужно.
 * Чтобы добавить новую заготовку, достаточно вызвать register() с новым именем.
 */
public final class DemoFixtures {

    public static final String DELIVERY = "delivery";
    public static final String PICKUP = "pickup";
    public static final String CANCELLED = "cancelled";

    private static final Product LAPTOP =
            new Product("SKU-100", "Ноутбук", new BigDecimal("79990.00"));
    private static final Product MOUSE =
            new Product("SKU-101", "Мышь", new BigDecimal("2490.00"));
    private static final Product BOOK =
            new Product("SKU-200", "Книга", new BigDecimal("1200.00"));
    private static final Product PEN =
            new Product("SKU-201", "Ручка", new BigDecimal("150.00"));
    private static final Product HEADPHONES =
            new Product("SKU-300", "Наушники", new BigDecimal("5990.00"));

    private DemoFixtures() {
    }

    public static void registerAll(OrderFixtureRegistry registry) {
        registry.register(DELIVERY, createDeliveryOrder());
        registry.register(PICKUP, createPickupOrder());
        registry.register(CANCELLED, createCancelledOrder());
    }

    public static Order createDeliveryOrder() {
        Order order = new Order(
                "ORD-DELIVERY-001",
                new Customer("Алексей Смирнов", "+7 900 100-10-10"),
                DeliveryType.DELIVERY,
                OrderStatus.NEW
        );
        order.setDeliveryDetails(new DeliveryDetails(
                "г. Москва, ул. Ленина, д. 10",
                "Алексей Смирнов"
        ));
        order.addItem(LAPTOP, 1, LAPTOP.getPrice());
        order.addItem(MOUSE, 2, MOUSE.getPrice());
        return order;
    }

    public static Order createPickupOrder() {
        Order order = new Order(
                "ORD-PICKUP-002",
                new Customer("Мария Иванова", "+7 900 200-20-20"),
                DeliveryType.PICKUP,
                OrderStatus.CONFIRMED
        );
        order.addItem(BOOK, 3, BOOK.getPrice());
        order.addItem(PEN, 5, PEN.getPrice());
        return order;
    }

    public static Order createCancelledOrder() {
        Order order = new Order(
                "ORD-CANCELLED-003",
                new Customer("Пётр Сидоров", "+7 900 300-30-30"),
                DeliveryType.DELIVERY,
                OrderStatus.CANCELLED
        );
        order.setDeliveryDetails(new DeliveryDetails(
                "г. Санкт-Петербург, Невский пр., д. 5",
                "Пётр Сидоров"
        ));
        order.setNote("Клиент отменил заказ до отправки");
        order.addItem(HEADPHONES, 1, HEADPHONES.getPrice());
        return order;
    }
}