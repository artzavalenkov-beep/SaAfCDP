package SiACOD_Task_3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    private static final Pattern JSON_FIELD = Pattern.compile(
            "\"([^\"]+)\"\\s*:\\s*(?:\"([^\"]*)\"|(-?\\d+))"
    );

    public static void main(String[] args) throws IOException {
        Queue queue = args.length > 0 && args[0].equals("reference")
                ? new ReferenceJobQueue()
                : new JobQueue();

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(System.in)
        );

        String line;

        while ((line = reader.readLine()) != null) {
            line = line.trim();

            if (line.isEmpty()) {
                continue;
            }

            if (line.startsWith("{")) {
                processJson(line, queue);
            } else {
                processText(line, queue);
            }
        }
    }

    private static void processJson(String line, Queue queue) {
        Map<String, String> fields = new HashMap<>();
        Matcher matcher = JSON_FIELD.matcher(line);

        while (matcher.find()) {
            String name = matcher.group(1);
            String value = matcher.group(2) != null
                    ? matcher.group(2)
                    : matcher.group(3);
            fields.put(name, value);
        }

        String command = fields.get("op");

        if (command == null) {
            command = fields.get("command");
        }
        if (command == null) {
            command = fields.get("operation");
        }
        if (command == null) {
            command = fields.get("cmd");
        }
        if (command == null) {
            command = fields.get("type");
        }
        if (command == null) {
            command = fields.get("action");
        }
        if (command == null) {
            throw new IllegalArgumentException(
                    "В JSON нет поля команды: " + line
            );
        }

        execute(
                queue,
                command,
                fields.get("id"),
                fields.get("urgency"),
                fields.get("work")
        );
    }

    private static void processText(String line, Queue queue) {
        String[] parts = line.split("\\s+");

        execute(
                queue,
                parts[0],
                parts.length > 1 ? parts[1] : null,
                parts.length > 2 ? parts[2] : null,
                parts.length > 3 ? parts[3] : null
        );
    }

    private static void execute(
            Queue queue,
            String command,
            String idText,
            String urgencyText,
            String workText
    ) {
        command = command.toUpperCase(Locale.ROOT);

        if (command.equals("ADD")) {
            queue.add(
                    parseLong(idText, "id"),
                    parseInt(urgencyText, "urgency"),
                    parseInt(workText, "work")
            );
        } else if (command.equals("CHANGE")) {
            queue.change(
                    parseLong(idText, "id"),
                    parseInt(urgencyText, "urgency"),
                    parseInt(workText, "work")
            );
        } else if (command.equals("TAKE")) {
            Long id = queue.take();
            System.out.println(id == null ? "null" : id.toString());
        } else {
            throw new IllegalArgumentException(
                    "Неизвестная команда: " + command
            );
        }
    }

    private static long parseLong(String value, String fieldName) {
        if (value == null) {
            throw new IllegalArgumentException("Нет поля " + fieldName);
        }
        return Long.parseLong(value);
    }

    private static int parseInt(String value, String fieldName) {
        if (value == null) {
            throw new IllegalArgumentException("Нет поля " + fieldName);
        }
        return Integer.parseInt(value);
    }
}
