package Service;
import Model.Student;

import java.util.*;
public class StudentService {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student){
        students.add(student);
        IO.println("Student added succesfully");
    }
     public void viewstudents(){
        if(students.isEmpty()){
            IO.println("No Students data is to display");
        }
        else{
            for(Student s:students){
                IO.println(s);
            }
        }
     }
   public void updatestudent(int id, String newname,double newmarks){
        for(Student s: students) {
            if (s.getId() == id) {
                s.setName(newname);
                s.setMarks(newmarks);
                IO.println("student updated sucesfully");
                return;// exit method after updating
            }
        }
                IO.println("student with id " + id + " not found");

        }
   public void deletestudent(int id){
      boolean removed =  students.removeIf(student -> student.getId()== id);
        if(removed){
            IO.println("student deleted succesfully");
        }
        else{
            IO.println("student with id " + id + " not found");
        }
   }
}