package SiACODE_Task_2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderFixtureRegistryTest {

    private OrderFixtureRegistry registry;

    @BeforeEach
    void setUp() {
        registry = new OrderFixtureRegistry();
        DemoFixtures.registerAll(registry);
    }

    @Test
    void allDemoFixturesAreAvailableByName() {
        assertEquals(
                Set.of(DemoFixtures.DELIVERY, DemoFixtures.PICKUP, DemoFixtures.CANCELLED),
                registry.names()
        );
    }

    @Test
    void createReturnsCopyNotPrototype() {
        Order first = registry.create(DemoFixtures.DELIVERY);
        Order second = registry.create(DemoFixtures.DELIVERY);

        assertNotSame(first, second);
        assertNotSame(first.getCustomer(), second.getCustomer());
        assertNotSame(first.getItems().get(0), second.getItems().get(0));
    }

    @Test
    void spoiledFirstCopyDoesNotAffectSecondCopy() {
        Order first = registry.create(DemoFixtures.DELIVERY);
        first.setNumber("BROKEN");
        first.getCustomer().setFullName("Испорченный клиент");
        first.getItems().get(0).setQuantity(100);
        first.getDeliveryDetails().setAddress("Испорченный адрес");

        Order second = registry.create(DemoFixtures.DELIVERY);

        assertEquals("ORD-DELIVERY-001", second.getNumber());
        assertEquals("Алексей Смирнов", second.getCustomer().getFullName());
        assertEquals(1, second.getItems().get(0).getQuantity());
        assertEquals("г. Москва, ул. Ленина, д. 10",
                second.getDeliveryDetails().getAddress());
        assertSame(second, second.getItems().get(0).getOrder());
    }

    @Test
    void newFixtureCanBeRegisteredFromOutside() {
        Order custom = new Order(
                "ORD-CUSTOM-004",
                new Customer("Свой клиент", "+7 000 000-00-00"),
                DeliveryType.PICKUP,
                OrderStatus.NEW
        );
        Product product = new Product(
                "CUSTOM-1",
                "Свой товар",
                new BigDecimal("123.45")
        );
        custom.addItem(product, 7, product.getPrice());

        registry.register("custom", custom);

        Order copy = registry.create("custom");
        assertEquals("Свой клиент", copy.getCustomer().getFullName());
        assertEquals(7, copy.getItems().get(0).getQuantity());

        copy.getCustomer().setFullName("Испорчено");
        copy.getItems().get(0).setQuantity(1);

        Order secondCopy = registry.create("custom");
        assertEquals("Свой клиент", secondCopy.getCustomer().getFullName());
        assertEquals(7, secondCopy.getItems().get(0).getQuantity());
    }

    @Test
    void registryDependsOnPrototypeInterfaceAndCallsCopy() {
        AtomicInteger copyCalls = new AtomicInteger();
        Prototype<Order> recordingPrototype = () -> {
            copyCalls.incrementAndGet();
            return DemoFixtures.createPickupOrder();
        };

        registry.register("recording", recordingPrototype);

        Order first = registry.create("recording");
        Order second = registry.create("recording");

        assertEquals(2, copyCalls.get());
        assertNotSame(first, second);
    }

    @Test
    void unknownFixtureThrows() {
        assertThrows(
                IllegalArgumentException.class,
                () -> registry.create("unknown")
        );
    }

    @Test
    void duplicateRegistrationThrows() {
        assertThrows(
                IllegalArgumentException.class,
                () -> registry.register(
                        DemoFixtures.DELIVERY,
                        DemoFixtures.createDeliveryOrder()
                )
        );
    }

    @Test
    void cancelledFixtureKeepsItsStateAfterCopy() {
        Order copy = registry.create(DemoFixtures.CANCELLED);

        assertEquals(OrderStatus.CANCELLED, copy.getStatus());
        assertNotNull(copy.getNote());
        assertNotNull(copy.getDeliveryDetails());
    }

    @Test
    void sharedDictionariesAreCommonForAllOrders() {
        Order delivery = registry.create(DemoFixtures.DELIVERY);
        Order pickup = registry.create(DemoFixtures.PICKUP);

        assertSame(delivery.getCurrency(), pickup.getCurrency());
        assertSame(delivery.getTaxRates(), pickup.getTaxRates());
        assertSame(Currency.getInstance(), pickup.getCurrency());
        assertSame(TaxRateTable.getInstance(), pickup.getTaxRates());
    }
}
