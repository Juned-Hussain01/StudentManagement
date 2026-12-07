package com.cfs.StudentAPI.service;

import com.cfs.StudentAPI.model.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentSevice {

    private final List<Student> StudentList = new ArrayList<>();

    public StudentSevice(){
        StudentList.add(new Student(101,"Karan",100));
        StudentList.add(new Student(102,"Aryan",10));
    }

    public List<Student> getStudentList() {
        return StudentList;
    }

    public Student getStudentById(int id){

        for(Student student :StudentList){
            if(student.getId()==id){
                return student;
            }
        }
        return null;
    }
}
