package semestr1.practice13.Task1;

import java.util.HashMap;
import java.util.Map;

public class Task1StudentGradeBook {
    public static String format(double number){
        int cents = (int) Math.round(number*100);
        int rest = cents % 100;
        String restText = "" + rest;
        if(rest<10){
            restText = "0" + rest;
        }
        return (cents/100) + "." + restText;
    }
    public static void main(String[] args){
        System.out.println("================ \uD83C\uDF93 ЕЛЕКТРОННИЙ ЖУРНАЛ СТУДЕНТА ================");
        StudentGradeBook book = new StudentGradeBook("Олександр Коваленко");
        System.out.println("Студент: " + book.getStudentName());
        book.setGrade("Java", 95);
        book.setGrade("Алгоритми", 82);
        book.setGrade("Вища математика", 54);
        book.setGrade("База даних", 89);
        book.setGrade("Фізика", 48);

        if (!book.setGrade("Java", 120)){
            System.out.println("⚠\uFE0F Відхилено некоректну оцінку: Java -> 120");
        }
        System.out.println();
        System.out.println("--- Стан до відсіву (" + book.getGradesCopy().size() + " предметів) ---");
        System.out.println("  • Середній бал:      " + format(book.getAverageGrade()));
        String best = book.getBestSubject();
        System.out.println("  • Найкращий предмет: " + best + " (" + book.getGrade(best) + ")");
        System.out.println("  • Оцінка з \"Англійська\" (getOrDefault): " + book.getGrade("Англійська"));

        System.out.println();
        System.out.println("--- Очищення нескладених предметів (< 60) через Iterator ---");

        String names = "";
        for (Map.Entry<String, Integer> entry : book.getGradesCopy().entrySet()){
            if (entry.getValue() < 60) {
                if (!names.isEmpty())
                    names += ", ";
                names += entry.getKey();
            }
        }
        int removed = book.removeFailingSubjects(60);
        System.out.println("\uD83D\uDDD1\uFE0F Видалено предметів: " + removed + " (" + names + ")");
        System.out.println("  • Залишилось предметів: " + book.getGradesCopy().size());
        System.out.println("  • Новий середній бал:   " + format(book.getAverageGrade()));
        System.out.println();

        System.out.println("--- Перевірка захисної копії ---");
        HashMap<String, Integer> copy = book.getGradesCopy();
        copy.clear();
        System.out.println(" Розмір copy після clear(): " + copy.size() + " | Розмір у журналі: " + book.getGradesCopy().size());
        System.out.println("================================================================");

    }
}
