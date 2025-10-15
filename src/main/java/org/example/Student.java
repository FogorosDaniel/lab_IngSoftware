package org.example;


public class Student {
    private String nume;
    private String prenume;
    private int grupa;
    int[] note;

    public Student(String nume, String prenume, int grupa, int[] note) {
        if (note.length != 5) {
            throw new IllegalArgumentException("maxim 5 note");
        }

        this.nume = nume;
        this.prenume = prenume;
        this.grupa = grupa;
        this.note = note;
    }
    public String getNume() {
        return nume;
    }
    public String getPrenume() {
        return prenume;
    }
    public int getGrupa() {
        return grupa;
    }
    public int[] getNote() {
        return note;
    }

    public double calculeazaMedia() {
        double suma = 0;
        for (double nota : note) {
            suma += nota;
        }
        return suma / note.length;
    }

}
