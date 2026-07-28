package com.example.demo.Service;

import com.example.demo.entity.Student;
import com.example.demo.entity.StudentDTO;

import java.util.List;

public interface IstudentService  {

    public int GenerateId();

    public void CreatingStd(StudentDTO std);

    public Student FindStdbyID(int StdID);
    public List<Student> FindAllStudents();
//    public void UpdateStd(int StdID);
public void UpdatingStudent(Student student);
    public void DeleteStd(int id);

}

