
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.io.TempDir;

import java.time.LocalDate;
import java.time.Period;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @TempDir
    Path tempDir;

    // Вспомогательный метод для создания студентов
    private List<Student> createStudents() {
        return Arrays.asList(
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
    }

    // ТЕСТ 1. Фильтрация и сортировка студентов
    @Test
    @DisplayName("Фильтрация студентов третьего курса с GPA от 4.0")
    void testFilterAndSortStudents() {

        List<Student> students = createStudents();

        List<String> result = Main.filterAndSortStudents(students);

        assertEquals(
                Arrays.asList("Anna", "Ivan", "Maria", "Olga"),
                result
        );
    }

    // ТЕСТ 2. Проверка среднего GPA
    @Test
    @DisplayName("Вычисление среднего GPA")
    void testCalculateAverageGpa() {

        List<Student> students = createStudents();

        double result = Main.calculateAverageGpa(students);

        assertEquals(4.32, result, 0.001);
    }

    // ТЕСТ 3. Проверка суммы GPA
    @Test
    @DisplayName("Вычисление суммы GPA")
    void testCalculateSumGpa() {

        List<Student> students = createStudents();

        double result = Main.calculateSumGpa(students);

        assertEquals(43.2, result, 0.001);
    }

    // ТЕСТ 4. Подсчёт количества студентов
    @Test
    @DisplayName("Подсчёт количества студентов")
    void testCountStudents() {

        List<Student> students = createStudents();

        long result = Main.countStudents(students);

        assertEquals(10, result);
    }

    // ТЕСТ 5. Проверка anyMatch
    @Test
    @DisplayName("Поиск хотя бы одного студента с GPA от 4.8")
    void testHasExcellentStudent() {

        List<Student> students = createStudents();

        boolean result = Main.hasExcellentStudent(students);

        assertTrue(result);
    }

    // ТЕСТ 6. Проверка allMatch
    @Test
    @DisplayName("Проверка GPA всех студентов")
    void testAllStudentsPassed() {

        List<Student> students = createStudents();

        boolean result = Main.allStudentsPassed(students);

        assertTrue(result);
    }

    // ТЕСТ 7. Группировка студентов по курсам
    @Test
    @DisplayName("Группировка студентов по курсам")
    void testGroupByYear() {

        List<Student> students = createStudents();

        Map<Integer, List<Student>> result = Main.groupByYear(students);

        assertEquals(4, result.size());
        assertEquals(5, result.get(3).size());
        assertEquals(2, result.get(1).size());
        assertEquals(2, result.get(2).size());
        assertEquals(1, result.get(4).size());
    }

    // ТЕСТ 8. Поиск студента с максимальным GPA
    @Test
    @DisplayName("Поиск студента с максимальным GPA")
    void testFindBestStudent() {

        List<Student> students = createStudents();

        Optional<Student> result = Main.findBest(students);

        assertTrue(result.isPresent());
        assertEquals("Maria", result.get().getName());
        assertEquals(4.9, result.get().getGpa(), 0.001);
    }

    // ТЕСТ 9. Поиск лучшего студента в пустом списке
    @Test
    @DisplayName("Проверка поиска в пустом списке")
    void testFindBestInEmptyList() {

        List<Student> students = Collections.emptyList();

        Optional<Student> result = Main.findBest(students);

        assertTrue(result.isEmpty());
    }

    // ТЕСТ 10. Проверка Optional.map и orElse
    @Test
    @DisplayName("Получение отчёта о студенте через Optional")
    void testGetStudentReport() {

        Student student = new Student(
                "Maria", 3, 4.9,
                LocalDate.of(2004, 11, 15)
        );

        Optional<Student> result = Optional.of(student);

        String report = Main.getStudentReport(result);

        assertEquals("Maria, GPA = 4.9", report);
    }

    // ТЕСТ 11. Проверка orElse для пустого Optional
    @Test
    @DisplayName("Получение сообщения при пустом Optional")
    void testGetStudentReportEmpty() {

        Optional<Student> result = Optional.empty();

        String report = Main.getStudentReport(result);

        assertEquals("Нет данных", report);
    }

    // ТЕСТ 12. Проверка orElseThrow
    @Test
    @DisplayName("Получение студента через orElseThrow")
    void testGetBestStudentOrThrow() {

        Student student = new Student(
                "Ivan", 3, 4.8,
                LocalDate.of(2004, 5, 12)
        );

        Student result = Main.getBestStudentOrThrow(
                Optional.of(student)
        );

        assertEquals("Ivan", result.getName());
    }

    // ТЕСТ 13. Проверка исключения для пустого Optional
    @Test
    @DisplayName("Исключение при пустом Optional")
    void testGetBestStudentOrThrowEmpty() {

        Optional<Student> empty = Optional.empty();

        NoSuchElementException exception = assertThrows(
                NoSuchElementException.class,
                () -> Main.getBestStudentOrThrow(empty)
        );

        assertEquals(
                "Нет данных для выбора лучшего объекта",
                exception.getMessage()
        );
    }

    // ТЕСТ 14. Проверка вычисления возраста
    @Test
    @DisplayName("Вычисление возраста студента")
    void testStudentAge() {

        LocalDate birthDate = LocalDate.of(2004, 5, 12);

        Student student = new Student(
                "Ivan", 3, 4.8, birthDate
        );

        int expectedAge = Period.between(
                birthDate,
                LocalDate.now()
        ).getYears();

        assertEquals(expectedAge, student.getAge());
    }

    // ТЕСТ 15. Проверка чтения файла
    @Test
    @DisplayName("Чтение и сортировка строк файла")
    void testReadStudentFile() throws IOException {

        Path file = tempDir.resolve("students.txt");

        Files.write(
                file,
                Arrays.asList(
                        "Maria",
                        "",
                        "Ivan",
                        "Anna"
                )
        );

        List<String> result = Main.readStudentFile(file);

        assertEquals(
                Arrays.asList("Anna", "Ivan", "Maria"),
                result
        );
    }
}
