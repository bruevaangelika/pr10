
import java.time.LocalDate;
import java.time.Period;

public class Student {

    private String name;
    private int year;
    private double gpa;
    private LocalDate birthDate;

    // Конструктор
    public Student(String name, int year, double gpa, LocalDate birthDate) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }

        if (year < 1) {
            throw new IllegalArgumentException("Курс должен быть положительным");
        }

        if (Double.isNaN(gpa) || gpa < 0 || gpa > 5) {
            throw new IllegalArgumentException("Некорректный GPA");
        }

        if (birthDate == null || birthDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Некорректная дата рождения");
        }

        this.name = name;
        this.year = year;
        this.gpa = gpa;
        this.birthDate = birthDate;
    }

    // Получение имени
    public String getName() {
        return name;
    }

    // Получение курса
    public int getYear() {
        return year;
    }

    // Получение GPA
    public double getGpa() {
        return gpa;
    }

    // Получение даты рождения
    public LocalDate getBirthDate() {
        return birthDate;
    }

    // Вычисление возраста
    public int getAge() {
        return Period.between(birthDate, LocalDate.now()).getYears();
    }

    // Представление объекта в виде строки
    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", year=" + year +
                ", gpa=" + gpa +
                ", birthDate=" + birthDate +
                '}';
    }
}
