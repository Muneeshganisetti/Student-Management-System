package Main;
import Model.Student;
import Service.StudentService;


import java.util.Scanner;
public class StudentManagment {
    void main(){
        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();
        while(true){
            IO.println("Student Managment System");
            IO.println("1. Add Student");
            IO.println("2. View Students");
            IO.println("3. Update Student");
            IO.println("4. Delete Student");
            IO.println("5. Exit");
            IO.print("Enter your choice: ");
            int option  = sc.nextInt();
            switch(option){
                case 1:
                    IO.println("Enter Student id:");
                    int id = sc.nextInt();
                    IO.println("Enter Student name:");
                    String name = sc.next();
                    IO.println("Enter Student marks:");
                    double marks = sc.nextDouble();
                    service.addStudent(new Student(id,name,marks));
                    break;
                case 2:
                    service.viewstudents();
                    break;
                case 3:
                    IO.println("Enter Student id to update:");
                    int updatedid = sc.nextInt();
                    sc.nextLine();
                    IO.println("Enter new name:");
                    String newname = sc.nextLine();
                    IO.println("Enter new marks:");
                    double newmarks = sc.nextDouble();
                    service.updatestudent(updatedid,newname,newmarks);
                    break;
                case 4:
                    IO.println("Enter Student id to delete:");
                    int deletedid = sc.nextInt();
                    service.deletestudent(deletedid);
                    break;
                case 5:
                    IO.println("Exiting...");
                    sc.close();
                    return;
                default:
                    IO.println("Invalid option. Please try again.");
            }

        }
    }
}
