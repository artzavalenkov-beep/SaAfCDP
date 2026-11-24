package SiACODE_Task_2;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * Реестр заготовок заказов.
 *
 * Реестр ничего не знает о конкретных заготовках: их регистрируют снаружи
 * по имени. Поэтому добавление новой заготовки не требует изменения этого класса.
 * По имени реестр возвращает копию, а не сам прототип.
 */
public class OrderFixtureRegistry {

    private final Map<String, Prototype<Order>> fixtures = new LinkedHashMap<>();

    public void register(String name, Prototype<Order> fixture) {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(fixture, "fixture");

        if (name.isBlank()) {
            throw new IllegalArgumentException("Имя заготовки не должно быть пустым");
        }
        if (fixtures.containsKey(name)) {
            throw new IllegalArgumentException("Заготовка уже зарегистрирована: " + name);
        }

        fixtures.put(name, fixture);
    }

    public Order create(String name) {
        Prototype<Order> fixture = fixtures.get(name);
        if (fixture == null) {
            throw new IllegalArgumentException("Неизвестная заготовка: " + name);
        }
        return fixture.copy();
    }

    public Set<String> names() {
        return Collections.unmodifiableSet(fixtures.keySet());
    }
}
