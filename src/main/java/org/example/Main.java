package org.example;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Student> student = new ArrayList<>();

        student.add(new Student("Popescu", "Daniel", 211, new int[]{9, 8, 10, 7, 9}));
        student.add(new Student("Popescu", "Mircea", 211, new int[]{5, 4, 10, 6, 9}));
        student.add(new Student("Popescu", "Ana", 212, new int[]{9, 7, 6, 4, 3}));
        student.add(new Student("Popescu", "Madalina", 212, new int[]{5, 5, 5, 5, 5}));
        student.add(new Student("Popescu", "Robert", 213, new int[]{9, 8, 4, 8, 6}));
        student.add(new Student("Popescu", "Emil", 213, new int[]{6, 6, 10, 4, 7}));

        int grupa = 212;
        int promovati = 0;
        int nepromovati = 0;
        double sumaMedii = 0;
        int count = 0;

        System.out.println("Statisticile grupei: " + grupa);

        for (Student s : student) {
            if (s.getGrupa() == grupa) {
                double media = s.calculeazaMedia();

                if (media >= 5) {
                    promovati++;
                } else {
                    nepromovati++;
                }
                count++;
            }
        }
        if (count > 0) {
            System.out.println("Nr promovati: " + promovati);
            System.out.println("Nr nepromovati: " + nepromovati);
            System.out.println("Media clasei: " + String.format("%.2f", sumaMedii / count));
        }

    }

}