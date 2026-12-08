package SiACOD_Task_3;

import java.util.ArrayList;

public class ReferenceJobQueue implements Queue {
    private ArrayList<Job> jobs = new ArrayList<>();
    private JobPriorityComparator comparator = new JobPriorityComparator();

    private long nextArrival = 0;

    public void add(long id, int urgency, int work) {
        Job job = new Job(id, urgency, work, nextArrival);
        nextArrival++;

        jobs.add(job);
    }

    public boolean change(long id, int newUrgency, int newWork) {
        for (Job job : jobs) {
            if (job.getId() == id) {
                job.update(newUrgency, newWork);
                return true;
            }
        }

        return false;
    }

    public Long take() {
        if (jobs.isEmpty()) {
            return null;
        }

        int bestIndex = 0;

        for (int i = 1; i < jobs.size(); i++) {
            Job current = jobs.get(i);
            Job best = jobs.get(bestIndex);

            if (comparator.compare(current, best) > 0) {
                bestIndex = i;
            }
        }

        Job result = jobs.remove(bestIndex);
        return result.getId();
    }
}