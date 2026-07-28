package com.example.demo.Service;
import com.example.demo.Repository.studentRepo;
import com.example.demo.entity.Student;
import com.example.demo.entity.StudentDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class studentService implements IstudentService
{
    private final studentRepo repo;

    //Dependency injection so Springboot knows that repo and Service are working together
    public studentService(studentRepo repo)
    {
        this.repo = repo;
    }


    @Override
    public int GenerateId() {
        return this.repo.GenerateNext();
    }

    @Override
    public void CreatingStd(StudentDTO std) {
        this.repo.CreatingStudent(std);

    }

    @Override
    public Student FindStdbyID(int StdID) {
        return this.repo.FindbyID(StdID);
    }

    @Override
    public List<Student> FindAllStudents() {
        return this.repo.FindAllStd();
    }

    @Override
    public void UpdatingStudent(Student student)
    {
        this.repo.UpdateStudent(student);
    }

    @Override
    public void DeleteStd(int id)
    {
        this.repo.DeleteStudent(id);
    }
}