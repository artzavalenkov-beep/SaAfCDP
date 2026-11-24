package SiACODE_Task_2;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Позиция заказа.
 *
 * Позиция является изменяемой частью заказа (количество можно менять),
 * поэтому при копировании заказа создаётся новый объект позиции.
 * Ссылка на товар при этом остаётся общей: товар - неизменяемая запись каталога.
 * Обратная ссылка на заказ переписывается на новый заказ.
 */
public class OrderItem {

    private final Product product;
    private final BigDecimal unitPrice;
    private int quantity;
    private Order order;

    OrderItem(Order order, Product product, int quantity, BigDecimal unitPrice) {
        this.order = Objects.requireNonNull(order);
        this.product = Objects.requireNonNull(product);
        this.unitPrice = Objects.requireNonNull(unitPrice);
        setQuantity(quantity);
    }

    /**
     * Конструктор копирования.
     *
     * @param other       копируемая позиция
     * @param targetOrder заказ, на который должна ссылаться новая позиция
     */
    public OrderItem(OrderItem other, Order targetOrder) {
        this.order = Objects.requireNonNull(targetOrder);
        this.product = other.product;
        this.unitPrice = other.unitPrice;
        this.quantity = other.quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Количество должно быть положительным");
        }
        this.quantity = quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public Order getOrder() {
        return order;
    }

    public BigDecimal total() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
}
