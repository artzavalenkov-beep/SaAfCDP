package SiACODE_Task_2;

import java.util.Objects;

/**
 * Общий справочник валюты.
 *
 * Это Singleton: на всю программу существует ровно один объект валюты.
 * Заказы и их копии должны ссылаться на один и тот же экземпляр.
 */
public final class Currency {

    private static final Currency INSTANCE = new Currency("RUB", "₽");

    private final String code;
    private final String symbol;

    private Currency(String code, String symbol) {
        this.code = Objects.requireNonNull(code);
        this.symbol = Objects.requireNonNull(symbol);
    }

    public static Currency getInstance() {
        return INSTANCE;
    }

    public String getCode() {
        return code;
    }

    public String getSymbol() {
        return symbol;
    }

    @Override
    public String toString() {
        return code;
    }
}
