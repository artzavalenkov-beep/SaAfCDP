package SiACOD_Task_3;

import java.util.Comparator;

public class JobPriorityComparator implements Comparator<Job> {
    @Override
    public int compare(Job first, Job second) {
        int result = Integer.compare(first.getUrgency(), second.getUrgency());
        if (result != 0) {
            return result;
        }
        result = Integer.compare(second.getWork(), first.getWork());
        if (result != 0) {
            return result;
        }
        return Long.compare(second.getArrival(), first.getArrival());
    }

}
