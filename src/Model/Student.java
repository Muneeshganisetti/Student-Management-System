 package Model;
 public class Student{
    private int id;
    private String name;
    private double Marks;

     public Student(int id, String name, double marks) {
         this.id = id;
         this.name = name;
         this.Marks = marks;
     }

     public int getId() {
         return id;
     }

     public void setId(int id) {
         this.id = id;
     }

     public String getName() {
         return name;
     }

     public void setName(String name) {
         this.name = name;
     }

     public double getMarks() {
         return Marks;
     }

     public void setMarks(double marks) {
          this.Marks  = marks;
     }

     @Override
     public String toString() {
         return "Student{" +
                 "id=" + id +
                 ", name='" + name + '\'' +
                 ", Marks=" + Marks +
                 '}';
     }
 }