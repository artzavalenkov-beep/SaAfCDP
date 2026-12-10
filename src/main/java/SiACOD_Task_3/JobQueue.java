package SiACOD_Task_3;

public class JobQueue implements Queue {
    private final Heap heap;
    private long nextArrival;

    public JobQueue() {
        this(new BinaryHeap(new JobPriorityComparator()));
    }

    public JobQueue(Heap heap) {
        this.heap = heap;
        this.nextArrival = 0;
    }

    @Override
    public void add(long id, int urgency, int work) {
        Job job = new Job(id, urgency, work, nextArrival);
        nextArrival++;

        heap.push(job);
    }

    @Override
    public boolean change(long id, int newUrgency, int newWork) {
        return heap.change(id, newUrgency, newWork);
    }

    @Override
    public Long take() {
        Job job = heap.pop();

        if (job == null) {
            return null;
        }

        return job.getId();
    }
}