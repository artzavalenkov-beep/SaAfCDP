package SiACODE_Task_2;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Неизменяемая запись общего каталога товаров.
 *
 * Товар - общий справочник, поэтому при копировании позиции заказа
 * ссылка на товар остаётся прежней.
 */
public final class Product {

    private final String sku;
    private final String name;
    private final BigDecimal price;

    public Product(String sku, String name, BigDecimal price) {
        this.sku = Objects.requireNonNull(sku);
        this.name = Objects.requireNonNull(name);
        this.price = Objects.requireNonNull(price);
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return name + " (" + sku + ")";
    }
}
