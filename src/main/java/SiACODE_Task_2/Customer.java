package SiACODE_Task_2;

import java.util.Objects;

/**
 * Клиент заказа. При копировании заказа клиент копируется полностью:
 * изменение имени в копии не должно затронуть заготовку.
 */
public class Customer {

    private String fullName;
    private String phone;

    public Customer(String fullName, String phone) {
        this.fullName = Objects.requireNonNull(fullName);
        this.phone = Objects.requireNonNull(phone);
    }

    /**
     * Конструктор копирования (ручное глубокое копирование).
     */
    public Customer(Customer other) {
        this(other.fullName, other.phone);
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = Objects.requireNonNull(fullName);
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = Objects.requireNonNull(phone);
    }

    @Override
    public String toString() {
        return fullName + ", " + phone;
    }
}
