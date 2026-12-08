package SiACOD_Task_3;

public class JobQueue implements Queue {
    private BinaryHeap heap;
    private long nextArrival;

    public JobQueue() {
        heap = new BinaryHeap(new JobPriorityComparator());
        nextArrival = 0;
    }

    public void add(long id, int urgency, int work) {
        Job job = new Job(id, urgency, work, nextArrival);
        nextArrival++;

        heap.push(job);
    }

    public boolean change(long id, int newUrgency, int newWork) {
        return heap.change(id, newUrgency, newWork);
    }

    public Long take() {
        Job job = heap.pop();

        if (job == null) {
            return null;
        }

        return job.getId();
    }
}