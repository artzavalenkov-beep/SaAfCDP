package SiACOD_Task_3;

public class Job {
    private final long id;
    private int urgency;
    private int work;
    private final long arrival;

    public Job(long id, int urgency, int work, long arrival) {
        this.id = id;
        this.urgency = urgency;
        this.work = work;
        this.arrival = arrival;
    }
    public long getId() {
        return id;
    }
    public int getUrgency() {
        return urgency;
    }
    public int getWork() {
        return work;
    }
    public long getArrival() {
        return arrival;
    }
    public void update(int newUrgency, int newWork) {
        this.urgency = newUrgency;
        this.work = newWork;
    }
}
