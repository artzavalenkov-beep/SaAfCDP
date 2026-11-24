package SiACODE_Task_2;

/**
 * Интерфейс прототипа: объект умеет создавать собственную копию.
 *
 * @param <T> тип копии
 */
public interface Prototype<T> {

    T copy();
}
