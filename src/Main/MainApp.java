package Main;

import Model.Student;
import View.StudentView;
import Contriler.StudentControler;

public class MainApp {

    public static void main(String[] args) {
       
        Student student = new Student(101, "Harendra Kumar", "Hyderabad");

        
        StudentView view = new StudentView();

        
        StudentControler controller = new StudentControler(student, view);

       
        controller.updateView();

       
        controller.setStudentName("Karan Aryan");
        controller.setStudentAddress("Delhi");

        System.out.println("\n--- After Update ---");
        controller.updateView();
    }
}
