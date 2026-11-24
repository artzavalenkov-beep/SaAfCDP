package SiACODE_Task_2;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

class OrderCopyTest {

    @Test
    void copyCreatesNewCustomerAndItems() {
        Order original = DemoFixtures.createDeliveryOrder();
        Order copy = original.copy();

        assertNotSame(original, copy);
        assertNotSame(original.getCustomer(), copy.getCustomer());
        assertNotSame(original.getItems(), copy.getItems());
        assertEquals(original.getCustomer().getFullName(), copy.getCustomer().getFullName());

        assertEquals(original.getItems().size(), copy.getItems().size());
        for (int i = 0; i < original.getItems().size(); i++) {
            OrderItem originalItem = original.getItems().get(i);
            OrderItem copiedItem = copy.getItems().get(i);

            assertNotSame(originalItem, copiedItem);
            assertEquals(originalItem.getQuantity(), copiedItem.getQuantity());
            assertEquals(originalItem.getUnitPrice(), copiedItem.getUnitPrice());
        }
    }

    @Test
    void copyCreatesNewDeliveryDetails() {
        Order original = DemoFixtures.createDeliveryOrder();
        Order copy = original.copy();

        assertNotNull(copy.getDeliveryDetails());
        assertNotSame(original.getDeliveryDetails(), copy.getDeliveryDetails());
        assertEquals(
                original.getDeliveryDetails().getAddress(),
                copy.getDeliveryDetails().getAddress()
        );
    }

    @Test
    void itemBackReferencesPointToTheirOwnOrder() {
        Order original = DemoFixtures.createDeliveryOrder();
        Order copy = original.copy();

        for (OrderItem item : original.getItems()) {
            assertSame(original, item.getOrder());
        }
        for (OrderItem item : copy.getItems()) {
            assertSame(copy, item.getOrder());
        }
        assertNotSame(original, copy.getItems().get(0).getOrder());
    }

    @Test
    void sharedDictionariesAreNotCopied() {
        Order original = DemoFixtures.createDeliveryOrder();
        Order copy = original.copy();

        assertSame(original.getCurrency(), copy.getCurrency());
        assertSame(Currency.getInstance(), copy.getCurrency());

        assertSame(original.getTaxRates(), copy.getTaxRates());
        assertSame(TaxRateTable.getInstance(), copy.getTaxRates());
    }

    @Test
    void productCatalogReferencesAreShared() {
        Order original = DemoFixtures.createDeliveryOrder();
        Order copy = original.copy();

        assertSame(
                original.getItems().get(0).getProduct(),
                copy.getItems().get(0).getProduct()
        );
    }

    @Test
    void changingCopyDoesNotAffectOriginal() {
        Order original = DemoFixtures.createDeliveryOrder();
        Order copy = original.copy();

        copy.setNumber("CHANGED");
        copy.setStatus(OrderStatus.CANCELLED);
        copy.getCustomer().setFullName("Изменённый клиент");
        copy.getCustomer().setPhone("000");
        copy.getItems().get(0).setQuantity(99);
        copy.getDeliveryDetails().setAddress("Другой адрес");

        assertEquals("ORD-DELIVERY-001", original.getNumber());
        assertEquals(OrderStatus.NEW, original.getStatus());
        assertEquals("Алексей Смирнов", original.getCustomer().getFullName());
        assertEquals("+7 900 100-10-10", original.getCustomer().getPhone());
        assertEquals(1, original.getItems().get(0).getQuantity());
        assertEquals("г. Москва, ул. Ленина, д. 10",
                original.getDeliveryDetails().getAddress());
    }

    @Test
    void copyKeepsScalarFields() {
        Order original = DemoFixtures.createCancelledOrder();
        Order copy = original.copy();

        assertEquals(original.getNumber(), copy.getNumber());
        assertEquals(original.getDeliveryType(), copy.getDeliveryType());
        assertEquals(original.getStatus(), copy.getStatus());
        assertEquals(original.getNote(), copy.getNote());
        assertEquals(0, original.total().compareTo(copy.total()));
    }

    @Test
    void pickupOrderHasNoDeliveryDetailsAfterCopy() {
        Order copy = DemoFixtures.createPickupOrder().copy();

        assertNull(copy.getDeliveryDetails());
        assertEquals(DeliveryType.PICKUP, copy.getDeliveryType());
    }
}
