
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

public class Main {

    // 1. Фильтрация студентов, получение имён и сортировка
    public static List<String> filterAndSortStudents(List<Student> students) {
        return students.stream()
                .filter(s -> s.getYear() == 3 && s.getGpa() >= 4.0)
                .map(Student::getName)
                .sorted()
                .collect(Collectors.toList());
    }

    // 2. Вычисление среднего GPA
    public static double calculateAverageGpa(List<Student> students) {
        return students.stream()
                .mapToDouble(Student::getGpa)
                .average()
                .orElse(0.0);
    }

    // 3. Вычисление суммы GPA
    public static double calculateSumGpa(List<Student> students) {
        return students.stream()
                .mapToDouble(Student::getGpa)
                .sum();
    }

    // 4. Подсчёт количества студентов
    public static long countStudents(List<Student> students) {
        return students.stream().count();
    }

    // 5. Проверка, есть ли студент с GPA >= 4.8
    public static boolean hasExcellentStudent(List<Student> students) {
        return students.stream()
                .anyMatch(s -> s.getGpa() >= 4.8);
    }

    // 6. Проверка, у всех ли студентов GPA >= 3.0
    public static boolean allStudentsPassed(List<Student> students) {
        return students.stream()
                .allMatch(s -> s.getGpa() >= 3.0);
    }

    // 7. Группировка студентов по курсу
    public static Map<Integer, List<Student>> groupByYear(List<Student> students) {
        return students.stream()
                .collect(Collectors.groupingBy(Student::getYear));
    }

    // 8. Поиск студента с максимальным GPA
    public static Optional<Student> findBest(List<Student> students) {
        return students.stream()
                .max(Comparator.comparingDouble(Student::getGpa));
    }

    // 9. Преобразование Optional<Student> в строку
    public static String getStudentReport(Optional<Student> student) {
        return student
                .map(s -> s.getName() + ", GPA = " + s.getGpa())
                .orElse("Нет данных");
    }

    // 10. Получение студента или выбрасывание исключения
    public static Student getBestStudentOrThrow(Optional<Student> student) {
        return student.orElseThrow(
                () -> new NoSuchElementException(
                        "Нет данных для выбора лучшего объекта"
                )
        );
    }

    // 11. Вывод возраста всех студентов
    public static void printStudentAges(List<Student> students) {
        students.forEach(s ->
                System.out.println(
                        s.getName() + " — " + s.getAge() + " лет"
                )
        );
    }

    // 12. Чтение и обработка файла через Files.lines и Stream
    public static List<String> readStudentFile(Path filePath) throws IOException {
        try (Stream<String> lines = Files.lines(filePath)) {
            return lines
                    .filter(line -> !line.isBlank())
                    .map(String::trim)
                    .sorted()
                    .collect(Collectors.toList());
        }
    }

    // Главный метод программы
    public static void main(String[] args) {

        // Создание списка студентов
        List<Student> students = Arrays.asList(
                new Student("Ivan", 3, 4.8,
                        LocalDate.of(2004, 5, 12)),
                new Student("Anna", 3, 4.5,
                        LocalDate.of(2003, 8, 20)),
                new Student("Petr", 2, 3.7,
                        LocalDate.of(2005, 2, 10)),
                new Student("Maria", 3, 4.9,
                        LocalDate.of(2004, 11, 15)),
                new Student("Alex", 1, 3.9,
                        LocalDate.of(2006, 3, 25)),
                new Student("Olga", 3, 4.2,
                        LocalDate.of(2003, 7, 5)),
                new Student("Dmitry", 2, 4.1,
                        LocalDate.of(2005, 9, 17)),
                new Student("Elena", 4, 4.7,
                        LocalDate.of(2002, 12, 1)),
                new Student("Sergey", 3, 3.8,
                        LocalDate.of(2004, 4, 8)),
                new Student("Natalia", 1, 4.6,
                        LocalDate.of(2006, 1, 30))
        );

        // Вывод всех студентов
        System.out.println("ВСЕ СТУДЕНТЫ");
        students.forEach(System.out::println);

        // 1. Фильтрация и сортировка
        System.out.println("\nФИЛЬТРАЦИЯ И СОРТИРОВКА");

        List<String> filteredStudents = filterAndSortStudents(students);
        filteredStudents.forEach(System.out::println);

        // 2. Агрегатные операции
        System.out.println("\nАГРЕГАТЫ");

        System.out.println("Средний GPA: " + calculateAverageGpa(students));
        System.out.println("Сумма GPA: " + calculateSumGpa(students));
        System.out.println("Количество студентов: " + countStudents(students));

        // 3. Проверка условий
        System.out.println("\nПРОВЕРКА УСЛОВИЙ");

        System.out.println("Есть студент с GPA >= 4.8: "
                + hasExcellentStudent(students));

        System.out.println("Все студенты имеют GPA >= 3.0: "
                + allStudentsPassed(students));

        // 4. Группировка
        System.out.println("\nГРУППИРОВКА ПО КУРСАМ");

        Map<Integer, List<Student>> groupedStudents = groupByYear(students);

        groupedStudents.forEach((year, list) -> {
            System.out.println("Курс " + year + ":");
            list.forEach(System.out::println);
        });

        // 5. Optional: непустой список
        System.out.println("\nOPTIONAL: НЕПУСТОЙ СПИСОК");

        Optional<Student> bestStudent = findBest(students);

        // map и orElse
        String report = getStudentReport(bestStudent);
        System.out.println("Результат поиска: " + report);

        // orElseThrow
        try {
            Student best = getBestStudentOrThrow(bestStudent);
            System.out.println("Лучший студент: " + best);
        } catch (NoSuchElementException e) {
            System.out.println("Исключение: "
                    + e.getClass().getSimpleName());
            System.out.println("Сообщение: " + e.getMessage());
        }

        // 6. Optional: пустой список
        System.out.println("\nOPTIONAL: ПУСТОЙ СПИСОК");

        List<Student> emptyStudents = Collections.emptyList();
        Optional<Student> emptyBest = findBest(emptyStudents);

        // map и orElse
        String emptyReport = getStudentReport(emptyBest);
        System.out.println("Результат поиска: " + emptyReport);

        // orElseThrow
        try {
            Student best = getBestStudentOrThrow(emptyBest);
            System.out.println("Лучший студент: " + best);
        } catch (NoSuchElementException e) {
            System.out.println("Исключение: "
                    + e.getClass().getSimpleName());
            System.out.println("Сообщение: " + e.getMessage());
        }

        // 7. Java Time
        System.out.println("\nВОЗРАСТ СТУДЕНТОВ");
        printStudentAges(students);

        // 8. Files.lines + Stream
        System.out.println("\nЧТЕНИЕ ФАЙЛА");

        Path filePath = Path.of("students.txt");

        try {
            List<String> fileLines = readStudentFile(filePath);
            fileLines.forEach(System.out::println);

        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        }
    }
}
