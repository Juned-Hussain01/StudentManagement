package com.cfs.StudentAPI.model;

public class Student {
    private int id;
    private String nama;
    private int marks;

    public Student(int id, String nama, int marks) {
        this.id = id;
        this.nama = nama;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }
}
