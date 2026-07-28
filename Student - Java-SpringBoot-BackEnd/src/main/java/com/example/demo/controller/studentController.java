package com.example.demo.controller;


import com.example.demo.Service.studentService;
import com.example.demo.entity.GeneralResponse;
import com.example.demo.entity.Student;
import com.example.demo.entity.StudentDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


//APIs
@RestController
@CrossOrigin(origins = "http://localhost:63342")
@RequestMapping("/api/students")
public class studentController {

    studentService stdService;
    public  studentController(studentService stdService)
    {

        this.stdService = stdService;
    }
       @GetMapping
       public ResponseEntity<List<Student>> FindallStd()
        {

            return ResponseEntity.ok(stdService.FindAllStudents());
        }


    //POST, insert new student
    //ResponseEntity <T> it takes any type (Generic)
    //GeneralResponse to have our message looks like json and to be able to write any messaage
    //{
    //   code: 500    NOTE in GeneralResponse mode we created we've HttpStatus variable HttpStatus provides several code,that's suitable for our service or controller method func
    //   message: "" (we write any message we want )
    //}
    @PostMapping("Add-New-Student")
    public ResponseEntity <GeneralResponse> AddStudent(@RequestBody StudentDTO stdDTO)
    {
        try{
            this.stdService.CreatingStd(stdDTO);
            GeneralResponse Response = new GeneralResponse(HttpStatus.CREATED, "Created Successfully");
            return ResponseEntity.status(HttpStatus.CREATED).body(Response);
        }
        catch(Exception ex)
        {
            GeneralResponse Response  = new GeneralResponse(HttpStatus.BAD_REQUEST, ex.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Response);
        }

    }

    //Find Student By ID
    @GetMapping("FindStudent/{StdID}")
    public ResponseEntity<?> Find_byID(@PathVariable int StdID)
    {
        //we'll use try / catch: in case student is not found
        try
        {

            return ResponseEntity.ok(this.stdService.FindStdbyID(StdID));
        }
        catch(Exception ex)
        {
            GeneralResponse response =
                    new GeneralResponse(HttpStatus.BAD_REQUEST, ex.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

    }

    ////    updating student account (all variables)
    @PutMapping("UpdateStudentInfo")
    public ResponseEntity<GeneralResponse> UpdateStd(@RequestBody Student student)
    {
        try {
            //Updated Successfully
            this.stdService.UpdatingStudent(student);

            GeneralResponse Response = new GeneralResponse(HttpStatus.OK, "Updated Successfully");
            return ResponseEntity.status(HttpStatus.OK).body(Response);
        }
        catch(Exception ex)
        {

            GeneralResponse Response = new GeneralResponse(HttpStatus.BAD_REQUEST, ex.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Response);
        }

    }
    @DeleteMapping("DeleteStudent/{id}")
    public ResponseEntity<GeneralResponse> DeleteStudent(@PathVariable int id)
    {
        try {

            stdService.DeleteStd(id);

            return ResponseEntity.ok(
                    new GeneralResponse(HttpStatus.OK,
                            "Deleted Successfully"));

        }
        catch (Exception ex)
        {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new GeneralResponse(HttpStatus.BAD_REQUEST,
                            ex.getMessage()));
        }
    }

//Spring (through Jackson) converts JSON into your Java object by
// matching JSON property names with Java property names (fields/getters/setters).



}
