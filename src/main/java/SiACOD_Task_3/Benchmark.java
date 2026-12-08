package SiACOD_Task_3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class Benchmark {
    private static final int RUNS = 5;
    private static long sink;

    public static void main(String[] args) {
        checkCorrectness();
        warmUp();

        int[] sizes = {1000, 5000, 10000, 20000};

        System.out.println("n      | Куча, мс | Список, мс | Ускорение");
        System.out.println("-------+----------+------------+----------");

        for (int n : sizes) {
            long heapTime = measure(true, n);
            long referenceTime = measure(false, n);

            double heapMillis = heapTime / 1_000_000.0;
            double referenceMillis = referenceTime / 1_000_000.0;
            double speedup = referenceMillis / heapMillis;

            System.out.printf(
                    Locale.ROOT,
                    "%-6d | %8.2f | %10.2f | %8.2fx%n",
                    n, heapMillis, referenceMillis, speedup
            );
        }
    }

    private static void checkCorrectness() {
        List<Long> heapOutput = new ArrayList<>();
        List<Long> referenceOutput = new ArrayList<>();

        execute(new JobQueue(), 5000, heapOutput);
        execute(new ReferenceJobQueue(), 5000, referenceOutput);

        if (!heapOutput.equals(referenceOutput)) {
            throw new AssertionError(
                    "Куча и эталон вернули разные последовательности ID"
            );
        }

        System.out.println("Проверка корректности пройдена");
    }

    private static void warmUp() {
        for (int i = 0; i < 2; i++) {
            sink += execute(new JobQueue(), 2000, null);
            sink += execute(new ReferenceJobQueue(), 2000, null);
        }
    }

    private static long measure(boolean useHeap, int n) {
        long[] times = new long[RUNS];

        for (int run = 0; run < RUNS; run++) {
            Queue queue = useHeap
                    ? new JobQueue()
                    : new ReferenceJobQueue();

            long start = System.nanoTime();
            sink += execute(queue, n, null);
            long end = System.nanoTime();

            times[run] = end - start;
        }

        Arrays.sort(times);
        return times[RUNS / 2];
    }

    private static long execute(
            Queue queue,
            int commandCount,
            List<Long> output
    ) {
        Random random = new Random(42);
        int nextId = 0;
        long checksum = 0;

        for (int i = 0; i < commandCount; i++) {
            int operation = random.nextInt(100);

            if (operation < 50) {
                queue.add(
                        nextId,
                        random.nextInt(1000),
                        random.nextInt(10000)
                );
                nextId++;
            } else if (operation < 75) {
                int id = nextId == 0
                        ? 0
                        : random.nextInt(nextId);

                queue.change(
                        id,
                        random.nextInt(1000),
                        random.nextInt(10000)
                );
            } else {
                Long id = queue.take();

                if (output != null) {
                    output.add(id);
                } else if (id != null) {
                    checksum = checksum * 31 + id;
                }
            }
        }

        return checksum;
    }
}
