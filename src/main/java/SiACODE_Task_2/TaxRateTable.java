package SiACODE_Task_2;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * Общая таблица ставок налога.
 *
 * Это Singleton: справочник существует в единственном экземпляре и
 * не копируется вместе с заказом.
 */
public final class TaxRateTable {

    private static final TaxRateTable INSTANCE = new TaxRateTable();

    private final Map<String, BigDecimal> rates = new HashMap<>();

    private TaxRateTable() {
        rates.put("STANDARD", new BigDecimal("0.20"));
        rates.put("REDUCED", new BigDecimal("0.10"));
        rates.put("ZERO", BigDecimal.ZERO);
    }

    public static TaxRateTable getInstance() {
        return INSTANCE;
    }

    public BigDecimal rateFor(String category) {
        BigDecimal rate = rates.get(category);
        if (rate == null) {
            throw new IllegalArgumentException("Неизвестная категория налога: " + category);
        }
        return rate;
    }
}
