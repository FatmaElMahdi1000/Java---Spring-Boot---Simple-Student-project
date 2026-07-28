package com.example.demo.Repository;
import com.example.demo.entity.Student;

import java.time.LocalDateTime;
import java.util.*;

import com.example.demo.entity.StudentDTO;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

//2 ways JPA can help writing even the SQL Statement
//Way#2 JDBC driver: if used we shall write the SQL statement ourselves

//if used JDBC: All database queries are in JDBC template,
//We'll get an instance of the JDBC Template


@Repository
public class studentRepo
{
    ////instead of creating new object of the jdbc template, we use: Springboot to help us keep crearing it
    //Dependency injection of _template inside the repo will help us, springboot will know that it must handle the objects/ new objects
     /// of our JdbcTemplate
    //JDBC methods / Business Logic
    JdbcTemplate _template; //for SQL statement
    //Function to Generate Student id

    public studentRepo(JdbcTemplate _template)
    {
        this._template = _template;

    }

    //Generating the IDs automatically by writing below SQL statement
    //Used JDBC (Driver manager)
    public int GenerateNext()
    {
        String SQL = "SELECT\n" +
                "    CASE\n" +
                "        WHEN MAX(StudID) IS NULL THEN 1\n" +
                "        ELSE MAX(StudID) + 1\n" +
                "    END AS GeneratedID\n" +
                "FROM Student";

        //_Template
        //returing one value: then we used queryForObject, returning integer
        //Integer not real int it's a wrapper class so, we conver to int
        return Integer.parseInt(_template.queryForObject(SQL, Integer.class).toString());

    }


    //adding new Student to the database:

    public void CreatingStudent(StudentDTO std)
    {
        String SQL = "INSERT INTO Student (StudID, StudentName, Age, StudentLevel, Created_At) " +
                "VALUES (?, ?, ?, ?, ?)";

        _template.update(SQL, GenerateNext(), std.getStudentName(),
                std.getAge(), std.getStudentLevel(), LocalDateTime.now());
        //Review the part of LocalDateTime.now();

    }

    //FInd Student BY ID //Review We added StdID to: the _template.queryForObject
    public Student FindbyID(int StdID)
    {
        String SQL = "SELECT * FROM Student WHERE StudID = ?";

        //Finding one object _Template
        return _template.queryForObject(
                SQL,
                (rs, rowNum) -> new Student(
                        rs.getInt("StudID"),
                        rs.getString("StudentName"),
                        rs.getInt("Age"),
                        rs.getString("StudentLevel"),
                        rs.getTimestamp("Created_At").toLocalDateTime()
                ),
                StdID      // <-- This binds to the ?
        );
    }


    //FIND ALL STUDENTS

    public List<Student> FindAllStd()
    {
        String SQL = "SELECT * FROM Student";

        List<Student> stds =  _template.query(SQL,   (rs, rowNum) ->
                new Student(
                rs.getInt("StudID"),
                rs.getString("StudentName"),
                rs.getInt("age"),
                rs.getString("studentLevel"),
                rs.getTimestamp("Created_At").toLocalDateTime()));
        return stds;

    }

//    updating student account (all variables)
    public void UpdateStudent(Student student)
    {
        String SQL = "UPDATE Student SET StudentName = ?, age = ?, studentLevel = ?  WHERE StudID = ? ";

        //find student by id, if it exists or not first, if exists, then we update

        _template.update(SQL, student.getStudentName(), student.getAge(),
                student.getStudentLevel(),  student.getStdID());

    }
    //deleting student
    public void DeleteStudent(int id)
    {
        String sql = "DELETE FROM Student WHERE StudID = ?";

        Student existingStudent = FindbyID(id);

        if(existingStudent == null)
        {
            throw new RuntimeException("Student not found.");
        }

        _template.update(sql, id);
    }

    }



