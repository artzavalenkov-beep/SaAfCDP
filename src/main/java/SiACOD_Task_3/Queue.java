package SiACOD_Task_3;

public interface Queue {
    void add(long id, int urgency, int work);

    boolean change(long id, int newUrgency, int newWork);

    Long take();
}