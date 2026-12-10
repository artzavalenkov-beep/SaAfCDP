package SiACOD_Task_3;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;

public class BinaryHeap implements Heap {
    private ArrayList<Job> heap = new ArrayList<>();
    private Comparator<Job> comparator;
    private HashMap<Long, Integer> positions = new HashMap<>();

    public BinaryHeap(Comparator<Job> comparator) {
        this.comparator = comparator;
    }
    @Override
    public int size() {
        return heap.size();
    }
    @Override
    public boolean isEmpty() {
        return heap.isEmpty();
    }

    private int parent(int index) {
        return (index - 1) / 2;
    }

    private int leftChild(int index) {
        return 2 * index + 1;
    }

    private int rightChild(int index) {
        return 2 * index + 2;
    }

    private boolean isHigherPriority(Job first, Job second) {
        return comparator.compare(first, second) > 0;
    }

    private void swap(int firstIndex, int secondIndex) {
        Job first = heap.get(firstIndex);
        Job second = heap.get(secondIndex);

        heap.set(firstIndex, second);
        heap.set(secondIndex, first);

        positions.put(second.getId(), firstIndex);
        positions.put(first.getId(), secondIndex);
    }
    @Override
    public Job peek() {
        if (heap.isEmpty()) {
            return null;
        }
        return heap.get(0);
    }
    @Override
    public void push(Job job) {
        int index = heap.size();

        heap.add(job);
        positions.put(job.getId(), index);

        siftUp(index);
    }

    private void siftUp(int index) {
        while (index > 0) {
            int parentIndex = parent(index);

            Job current = heap.get(index);
            Job parentJob = heap.get(parentIndex);

            if (!isHigherPriority(current, parentJob)) {
                break;
            }

            swap(index, parentIndex);
            index = parentIndex;
        }
    }
    @Override
    public Job pop() {
        if (heap.isEmpty()) {
            return null;
        }

        Job result = heap.get(0);

        Job last = heap.remove(heap.size() - 1);

        positions.remove(result.getId());

        if (!heap.isEmpty()) {
            heap.set(0, last);
            positions.put(last.getId(), 0);

            siftDown(0);
        }

        return result;
    }

    private void siftDown(int index) {
        while (true) {
            int left = leftChild(index);
            int right = rightChild(index);
            int bestIndex = index;

            if (left < heap.size()
                    && isHigherPriority(heap.get(left), heap.get(bestIndex))) {
                bestIndex = left;
            }

            if (right < heap.size()
                    && isHigherPriority(heap.get(right), heap.get(bestIndex))) {
                bestIndex = right;
            }

            if (bestIndex == index) {
                break;
            }

            swap(index, bestIndex);
            index = bestIndex;
        }
    }
    @Override
    public Job replaceTop(Job newJob) {
        if (heap.isEmpty()) {
            push(newJob);
            return null;
        }

        Job oldTop = heap.get(0);

        positions.remove(oldTop.getId());

        heap.set(0, newJob);
        positions.put(newJob.getId(), 0);

        siftDown(0);

        return oldTop;
    }
    @Override
    public void heapify(ArrayList<Job> jobs) {
        heap = jobs;

        positions.clear();

        for (int i = 0; i < heap.size(); i++) {
            Job job = heap.get(i);
            positions.put(job.getId(), i);
        }

        for (int i = heap.size() / 2 - 1; i >= 0; i--) {
            siftDown(i);
        }
    }
    @Override
    public boolean change(long id, int newUrgency, int newWork) {
        Integer index = positions.get(id);

        if (index == null) {
            return false;
        }

        Job job = heap.get(index);
        job.update(newUrgency, newWork);

        restore(index);

        return true;
    }

    private void restore(int index) {
        if (index > 0) {
            int parentIndex = parent(index);

            Job current = heap.get(index);
            Job parentJob = heap.get(parentIndex);

            if (isHigherPriority(current, parentJob)) {
                siftUp(index);
                return;
            }
        }

        siftDown(index);
    }

}