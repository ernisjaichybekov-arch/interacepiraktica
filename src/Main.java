import task.*;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        EducationCenter school = new School("№16 мектеп", "Кыргызстан", LocalDate.of(1990, 1, 12));
        EducationCenter university = new University("Манас", "Кыргызстан", LocalDate.of(1995, 2, 27));
        EducationCenter college = new College("Политех колледжи", "Кыргызстан", LocalDate.of(2000, 6, 22));

        Student[] students = new Student[10];
        students[0] = new Student("Эрнис", "Жайчыбеков", "Male", LocalDate.of(2024, 7, 22), school);
        students[1] = new Student("Асел", "Жумабаева", "Female", LocalDate.of(2023, 2, 11), university);
        students[2] = new Student("Нурлан", "Сыдыков", "Male", LocalDate.of(2022, 11, 12), college);
        students[3] = new Student("Айжан", "Калыкова", "Female", LocalDate.of(2024, 8, 21), university);
        students[4] = new Student("Бекзат", "Жоробеков", "Male", LocalDate.of(2020, 9, 3), school);
        students[5] = new Student("Динара", "Сатыбалдиева", "Female", LocalDate.of(2021, 9, 23), college);
        students[6] = new Student("Эрмек", "Токтосунов", "Male", LocalDate.of(2023, 6, 29), school);
        students[7] = new Student("Айпери", "Мамбетова", "Female", LocalDate.of(2023, 4, 7), university);
        students[8] = new Student("Руслан", "Жунусов", "Male", LocalDate.of(2024, 2, 1), college);
        students[9] = new Student("Айнура", "Кожомкулова", "Female", LocalDate.of(2022, 12, 7), university);

        printStudentsInfo(students);
    }

    public static void printStudentsInfo(Student[] students) {
        for (Student student : students) {
            student.getStudentInfo();
            student.getStudentsEducationCenter();
            student.getStudentsStudyingYear();
            System.out.println("-----------------------------");
        }
    }
}
