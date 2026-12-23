import java.util.*;

public class Main {
    private static final Map<String, Set<String>> groups = new HashMap<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt();
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> transferStudent();
                case 3 -> printGroup();
                case 4 -> findGroupsByStudent();
                case 5 -> printCounts();
                case 0 -> running = false;
                default -> System.out.println("Неверный пункт меню.");
            }
        }
        System.out.println("Выход.");
    }

    private static void printMenu() {
        System.out.println("\n=== Учёт студентов по группам ===");
        System.out.println("1. Добавить студента в группу");
        System.out.println("2. Перевести студента в другую группу");
        System.out.println("3. Вывести студентов группы");
        System.out.println("4. Найти группы студента");
        System.out.println("5. Количество студентов в каждой группе");
        System.out.println("0. Выход");
        System.out.print("Выбор: ");
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Введите число: ");
            }
        }
    }

    private static void addStudent() {
        System.out.print("Группа: ");
        String group = scanner.nextLine().trim();
        if (group.isEmpty()) {
            System.out.println("Название группы не может быть пустым.");
            return;
        }
        System.out.print("Студент: ");
        String student = scanner.nextLine().trim();
        if (student.isEmpty()) {
            System.out.println("Имя студента не может быть пустым.");
            return;
        }

        groups.computeIfAbsent(group, k -> new HashSet<>());
        boolean added = groups.get(group).add(student);
        System.out.println(added
                ? "Студент добавлен."
                : "Студент уже в этой группе.");
    }

    private static void transferStudent() {
        System.out.print("Студент: ");
        String student = scanner.nextLine().trim();
        System.out.print("Из группы: ");
        String from = scanner.nextLine().trim();
        System.out.print("В группу: ");
        String to = scanner.nextLine().trim();
        if (to.equals(from)) {
            System.out.println("Студент уже в группе " + to);
            return;
        }

        Set<String> fromSet = groups.get(from);
        if (fromSet == null || !fromSet.remove(student)) {
            System.out.println("Студент не найден в группе " + from);
            return;
        }
        // если старая группа пуста — удаляем её из Map
        if (fromSet.isEmpty()) {
            groups.remove(from);
        }
        groups.computeIfAbsent(to, k -> new HashSet<>()).add(student);
        System.out.println("Студент переведён из " + from + " в " + to);
    }

    private static void printGroup() {
        System.out.print("Группа: ");
        String group = scanner.nextLine().trim();
        Set<String> set = groups.get(group);
        if (set == null || set.isEmpty()) {
            System.out.println("Группа пуста или не существует.");
        } else {
            System.out.println("Студенты группы " + group + ":");
            set.forEach(s -> System.out.println(" - " + s));
        }
    }

    private static void findGroupsByStudent() {
        System.out.print("Студент: ");
        String student = scanner.nextLine().trim();
        List<String> found = new ArrayList<>();
        for (Map.Entry<String, Set<String>> e : groups.entrySet()) {
            if (e.getValue().contains(student)) {
                found.add(e.getKey());
            }
        }
        if (found.isEmpty()) {
            System.out.println("Студент не состоит ни в одной группе.");
        } else {
            System.out.println("Группы студента: " + found);
        }
    }

    private static void printCounts() {
        if (groups.isEmpty()) {
            System.out.println("Групп пока нет.");
            return;
        }
        groups.forEach((g, s) -> System.out.println(g + ": " + s.size() + " студ."));
    }
}