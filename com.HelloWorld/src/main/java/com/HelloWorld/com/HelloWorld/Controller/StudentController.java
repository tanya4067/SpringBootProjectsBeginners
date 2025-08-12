package com.HelloWorld.com.HelloWorld.Controller;
import java.util.*;
import com.HelloWorld.com.HelloWorld.Bean.StudentBean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
    //http:localhost/8080/student
    @GetMapping("/student")
    public StudentBean getStudentDetails()
    {
        StudentBean student1=new StudentBean(1,"Tanya","Kumari");
        return(student1);
    }
    // It is used to get the list of students
    @GetMapping("/student-list")
    public List<StudentBean> getListOfStudents()
    {
        ArrayList<StudentBean> listOfStudents=new ArrayList<>();
        listOfStudents.add(new StudentBean(2,"Arnav","Raj"));
        listOfStudents.add(new StudentBean(3,"Sahyog","Ahinsha"));
        listOfStudents.add(new StudentBean(4,"Prachi","Pandey"));
        return(listOfStudents);
    }
    //Spring Boot REST API with a path variable.
    //{id}- url template variable
    //http:localhost/8080/students/1
    @GetMapping("/students/{id}/{first-name}/{last-name}")
    public StudentBean getStudentPathVariable(@PathVariable("id") int studentId,
                                              @PathVariable("first-name") String firstName,
                                              @PathVariable("last-name") String lastName)
    {
        return(new StudentBean(studentId,firstName,lastName));
    }
    //Spring boot REST API with a query parameter RequestParam
    //https://localhost/students/query?id=1&firstName=Arnav&lastName=Raj
    @GetMapping("/students/query")
    public StudentBean studentRequestQuery(@RequestParam int id,@RequestParam String firstName,@RequestParam String lastName)
    {
        return(new StudentBean(id,firstName,lastName));
    }
//    PathVariable is used to bind the request paramter
    //RequestParam is used to extract the variable from a query and then used it further




}
