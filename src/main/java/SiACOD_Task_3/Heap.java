package SiACOD_Task_3;

import java.util.ArrayList;
import java.util.List;

public interface Heap {

    void push(Job job);

    Job pop();

    Job peek();

    int size();

    boolean isEmpty();

    Job replaceTop(Job newJob);

    void heapify(ArrayList<Job> jobs);

    boolean change(long id, int newUrgency, int newWork);
}