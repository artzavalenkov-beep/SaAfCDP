package SiACOD_Task_3;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Test {
    public static void main(String[] args) throws Exception {
        testPushPopPeekSize();
        testPriorityRules();
        testChangeRootAndInternalElements();
        testHeapify();
        testReplaceTop();
        testCustomMinOrdering();
        testMainTextInput();
        testMainJsonInput();
        testRandomAgainstReference();

        System.out.println("Все тесты пройдены");
    }

    private static BinaryHeap createMaxHeap() {
        return new BinaryHeap(new JobPriorityComparator());
    }

    private static void testPushPopPeekSize() {
        BinaryHeap heap = createMaxHeap();

        check(heap.size() == 0, "Размер новой кучи должен быть 0");
        check(heap.isEmpty(), "Новая куча должна быть пустой");
        check(heap.peek() == null, "peek пустой кучи должен вернуть null");
        check(heap.pop() == null, "pop пустой кучи должен вернуть null");

        heap.push(new Job(1, 5, 10, 0));
        heap.push(new Job(2, 5, 5, 1));
        heap.push(new Job(3, 8, 100, 2));

        check(heap.size() == 3, "После трёх push размер должен быть 3");
        check(heap.peek().getId() == 3, "В корне должна быть работа 3");
        check(heap.size() == 3, "peek не должен удалять элемент");

        check(heap.pop().getId() == 3, "Первой должна быть работа 3");
        check(heap.pop().getId() == 2, "Второй должна быть работа 2");
        check(heap.pop().getId() == 1, "Третьей должна быть работа 1");
        check(heap.isEmpty(), "Куча должна стать пустой");
    }

    private static void testPriorityRules() {
        BinaryHeap heap = createMaxHeap();

        Job earlier = new Job(1, 5, 10, 0);
        Job later = new Job(2, 5, 10, 1);

        heap.push(later);
        heap.push(earlier);

        check(heap.peek().getId() == 1,
                "При равных urgency и work раньше должна быть arrival 0");

        BinaryHeap workHeap = createMaxHeap();
        workHeap.push(new Job(1, 5, 20, 0));
        workHeap.push(new Job(2, 5, 10, 1));

        check(workHeap.peek().getId() == 2,
                "При равной urgency должен побеждать меньший work");
    }

    private static void testChangeRootAndInternalElements() {
        BinaryHeap heap = createMaxHeap();

        heap.push(new Job(1, 9, 10, 0));
        heap.push(new Job(2, 8, 10, 1));
        heap.push(new Job(3, 7, 10, 2));

        Job internal = new Job(4, 2, 10, 3);
        heap.push(internal);

        check(heap.change(4, 10, 10),
                "Существующая работа должна измениться");
        check(heap.peek().getId() == 4,
                "Внутренний элемент должен подняться в корень");
        check(internal.getArrival() == 3,
                "CHANGE не должен менять arrival");

        heap.change(4, 1, 10);
        check(heap.peek().getId() == 1,
                "После понижения корня работа 1 должна стать корнем");

        long removedId = heap.pop().getId();
        check(!heap.change(removedId, 100, 1),
                "Извлечённая работа должна игнорироваться");
        check(!heap.change(999, 100, 1),
                "Несуществующий ID должен игнорироваться");

        BinaryHeap workHeap = createMaxHeap();
        workHeap.push(new Job(10, 5, 10, 0));
        workHeap.push(new Job(20, 5, 20, 1));

        workHeap.change(10, 5, 30);
        check(workHeap.peek().getId() == 20,
                "После увеличения work работа 10 должна опуститься");
    }

    private static void testHeapify() {
        ArrayList<Job> jobs = new ArrayList<>();
        jobs.add(new Job(1, 4, 10, 0));
        jobs.add(new Job(2, 9, 10, 1));
        jobs.add(new Job(3, 6, 10, 2));
        jobs.add(new Job(4, 8, 10, 3));

        BinaryHeap heap = createMaxHeap();
        heap.heapify(jobs);

        check(heap.size() == 4, "heapify потерял элементы");
        check(heap.peek().getId() == 2, "Неверный корень после heapify");

        heap.change(1, 10, 10);
        check(heap.peek().getId() == 1,
                "positions должен быть правильным после heapify");

        check(heap.pop().getId() == 1, "Неверный pop после heapify 1");
        check(heap.pop().getId() == 2, "Неверный pop после heapify 2");
        check(heap.pop().getId() == 4, "Неверный pop после heapify 3");
        check(heap.pop().getId() == 3, "Неверный pop после heapify 4");
    }

    private static void testReplaceTop() {
        BinaryHeap heap = createMaxHeap();

        check(heap.replaceTop(new Job(1, 5, 10, 0)) == null,
                "replaceTop пустой кучи должен вернуть null");
        check(heap.size() == 1 && heap.peek().getId() == 1,
                "replaceTop пустой кучи должен добавить элемент");

        heap.push(new Job(2, 8, 10, 1));

        Job oldTop = heap.replaceTop(new Job(3, 1, 10, 2));

        check(oldTop.getId() == 2, "replaceTop вернул не старый корень");
        check(heap.peek().getId() == 1,
                "После replaceTop корнем должна стать работа 1");
        check(heap.size() == 2, "replaceTop изменил размер кучи");
        check(!heap.change(2, 100, 10),
                "Старый корень не должен оставаться в positions");
    }

    private static void testCustomMinOrdering() {
        BinaryHeap minHeap = new BinaryHeap(
                new JobPriorityComparator().reversed()
        );

        minHeap.push(new Job(1, 5, 10, 0));
        minHeap.push(new Job(2, 1, 10, 1));
        minHeap.push(new Job(3, 3, 10, 2));

        check(minHeap.pop().getId() == 2, "min-компаратор: первый pop");
        check(minHeap.pop().getId() == 3, "min-компаратор: второй pop");
        check(minHeap.pop().getId() == 1, "min-компаратор: третий pop");
    }

    private static void testMainTextInput() throws Exception {
        String input =
                "ADD 1 5 10\n" +
                        "ADD 2 5 20\n" +
                        "CHANGE 2 8 20\n" +
                        "TAKE\n" +
                        "CHANGE 2 100 1\n" +
                        "TAKE\n" +
                        "TAKE\n" +
                        "ADD 3 100 1\n";

        String output = runMain(input);
        check(output.equals("2\n1\nnull\n"),
                "Неверный результат Main для текста: " + output);
    }

    private static void testMainJsonInput() throws Exception {
        String input =
                "{\"op\":\"ADD\",\"id\":1,\"urgency\":5,\"work\":10}\n" +
                        "{\"command\":\"ADD\",\"id\":2,\"urgency\":5,\"work\":20}\n" +
                        "{\"cmd\":\"CHANGE\",\"id\":2,\"urgency\":8,\"work\":20}\n" +
                        "{\"type\":\"TAKE\"}\n" +
                        "{\"op\":\"CHANGE\",\"id\":2,\"urgency\":100,\"work\":1}\n" +
                        "{\"op\":\"TAKE\"}\n" +
                        "{\"op\":\"TAKE\"}\n" +
                        "{\"op\":\"ADD\",\"job\":{\"id\":3,\"urgency\":100,\"work\":1}}\n";

        String output = runMain(input);
        check(output.equals("2\n1\nnull\n"),
                "Неверный результат Main для JSONL: " + output);
    }

    private static String runMain(String input) throws Exception {
        InputStream oldIn = System.in;
        PrintStream oldOut = System.out;

        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setIn(new ByteArrayInputStream(input.getBytes("UTF-8")));
            System.setOut(new PrintStream(output, true, "UTF-8"));
            Main.main(new String[]{"heap"});
            return output.toString("UTF-8").replace("\r\n", "\n");
        } finally {
            System.setIn(oldIn);
            System.setOut(oldOut);
        }
    }

    private static void testRandomAgainstReference() {
        for (int seed = 0; seed < 30; seed++) {
            List<Long> heapOutput = runCommands(new JobQueue(), 2000, seed);
            List<Long> referenceOutput = runCommands(
                    new ReferenceJobQueue(), 2000, seed
            );

            check(heapOutput.equals(referenceOutput),
                    "Разные результаты на seed=" + seed);
        }
    }

    private static List<Long> runCommands(
            Queue queue,
            int commandCount,
            long seed
    ) {
        Random random = new Random(seed);
        List<Long> output = new ArrayList<>();
        int nextId = 0;

        for (int i = 0; i < commandCount; i++) {
            int operation = random.nextInt(100);

            if (operation < 45) {
                queue.add(
                        nextId++,
                        random.nextInt(21) - 10,
                        random.nextInt(101) - 50
                );
            } else if (operation < 75) {
                int id = nextId == 0 ? 0 : random.nextInt(nextId);
                queue.change(
                        id,
                        random.nextInt(21) - 10,
                        random.nextInt(101) - 50
                );
            } else {
                output.add(queue.take());
            }
        }

        while (true) {
            Long id = queue.take();
            output.add(id);

            if (id == null) {
                break;
            }
        }

        return output;
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
