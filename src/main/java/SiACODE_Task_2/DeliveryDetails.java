package SiACODE_Task_2;

import java.util.Objects;

/**
 * Данные доставки конкретного заказа.
 *
 * Это изменяемая часть заказа, поэтому при копировании создаётся
 * новый объект, а не переиспользуется старый.
 */
public class DeliveryDetails {

    private String address;
    private String recipient;

    public DeliveryDetails(String address, String recipient) {
        this.address = Objects.requireNonNull(address);
        this.recipient = Objects.requireNonNull(recipient);
    }

    /**
     * Конструктор копирования (ручное глубокое копирование).
     */
    public DeliveryDetails(DeliveryDetails other) {
        this(other.address, other.recipient);
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = Objects.requireNonNull(address);
    }

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = Objects.requireNonNull(recipient);
    }
}
