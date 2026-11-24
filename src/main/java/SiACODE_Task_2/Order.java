package SiACODE_Task_2;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Заказ - конкретный прототип.
 *
 * При копировании:
 *  - клиент копируется (новый объект);
 *  - данные доставки копируются (новый объект);
 *  - список позиций создаётся заново, каждая позиция копируется;
 *  - обратная ссылка каждой позиции переписывается на новый заказ;
 *  - валюта и таблица налогов остаются общими объектами-справочниками;
 *  - товары в позициях остаются общими объектами каталога.
 */
public class Order implements Prototype<Order> {

    private String number;
    private Customer customer;
    private final List<OrderItem> items = new ArrayList<>();
    private DeliveryType deliveryType;
    private DeliveryDetails deliveryDetails;
    private OrderStatus status;
    private String note;
    private final Currency currency;
    private final TaxRateTable taxRates;
    private String taxCategory;

    public Order(String number,
                 Customer customer,
                 DeliveryType deliveryType,
                 OrderStatus status) {
        this(number, customer, deliveryType, status,
                Currency.getInstance(), TaxRateTable.getInstance());
    }

    public Order(String number,
                 Customer customer,
                 DeliveryType deliveryType,
                 OrderStatus status,
                 Currency currency,
                 TaxRateTable taxRates) {
        this.number = Objects.requireNonNull(number);
        this.customer = Objects.requireNonNull(customer);
        this.deliveryType = Objects.requireNonNull(deliveryType);
        this.status = Objects.requireNonNull(status);
        this.currency = Objects.requireNonNull(currency);
        this.taxRates = Objects.requireNonNull(taxRates);
        this.taxCategory = "STANDARD";
    }

    /**
     * Конструктор копирования. Именно он реализует логику прототипа:
     * часть полей становится новыми объектами, часть остаётся общими ссылками.
     */
    public Order(Order other) {
        this.number = other.number;
        this.customer = new Customer(other.customer);
        this.deliveryType = other.deliveryType;
        this.deliveryDetails = other.deliveryDetails == null
                ? null
                : new DeliveryDetails(other.deliveryDetails);
        this.status = other.status;
        this.note = other.note;

        // Общие справочники не копируются.
        this.currency = other.currency;
        this.taxRates = other.taxRates;

        this.taxCategory = other.taxCategory;

        // Позиции копируются, а их обратная ссылка ведёт уже на этот заказ.
        for (OrderItem item : other.items) {
            this.items.add(new OrderItem(item, this));
        }
    }

    @Override
    public Order copy() {
        return new Order(this);
    }

    public void addItem(Product product, int quantity, BigDecimal unitPrice) {
        items.add(new OrderItem(this, product, quantity, unitPrice));
    }

    public BigDecimal subtotal() {
        BigDecimal sum = BigDecimal.ZERO;
        for (OrderItem item : items) {
            sum = sum.add(item.total());
        }
        return sum;
    }

    public BigDecimal total() {
        BigDecimal subtotal = subtotal();
        BigDecimal rate = taxRates.rateFor(taxCategory);
        return subtotal.add(subtotal.multiply(rate)).setScale(2, RoundingMode.HALF_UP);
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = Objects.requireNonNull(number);
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public DeliveryType getDeliveryType() {
        return deliveryType;
    }

    public void setDeliveryType(DeliveryType deliveryType) {
        this.deliveryType = Objects.requireNonNull(deliveryType);
    }

    public DeliveryDetails getDeliveryDetails() {
        return deliveryDetails;
    }

    public void setDeliveryDetails(DeliveryDetails deliveryDetails) {
        this.deliveryDetails = deliveryDetails;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = Objects.requireNonNull(status);
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public Currency getCurrency() {
        return currency;
    }

    public TaxRateTable getTaxRates() {
        return taxRates;
    }

    public String getTaxCategory() {
        return taxCategory;
    }

    public void setTaxCategory(String taxCategory) {
        this.taxCategory = Objects.requireNonNull(taxCategory);
    }

    public String describe() {
        StringBuilder text = new StringBuilder();
        text.append("Заказ ").append(number)
                .append(" [").append(status).append("]")
                .append(", ").append(deliveryType).append('\n');
        text.append("Клиент: ").append(customer.getFullName())
                .append(" (").append(customer.getPhone()).append(")\n");

        if (deliveryDetails != null) {
            text.append("Доставка: ").append(deliveryDetails.getAddress())
                    .append(", получатель: ").append(deliveryDetails.getRecipient())
                    .append('\n');
        }

        for (OrderItem item : items) {
            text.append("  - ").append(item.getProduct().getName())
                    .append(" x ").append(item.getQuantity())
                    .append(" = ").append(item.total())
                    .append(" ").append(currency.getCode())
                    .append('\n');
        }

        text.append("Итого с налогом: ").append(total())
                .append(" ").append(currency.getCode()).append('\n');

        if (note != null) {
            text.append("Примечание: ").append(note).append('\n');
        }

        return text.toString();
    }
}
