package Contriler;

import Model.Student;
import View.StudentView;

public class StudentControler {
    private Student model;
    private StudentView view;

    public StudentControler(Student model, StudentView view){
        this.model = model;
        this.view = view;
    }

   
    public void setStudentId(int id){
        model.setId(id);
    }

    public void setStudentName(String name){
        model.setName(name);
    }

    public void setStudentAddress(String address){
        model.setAddress(address);
    }

   
    public int getStudentId(){
        return model.getId();
    }

    public String getStudentName(){
        return model.getName();
    }

    public String getStudentAddress(){
        return model.getAddress();
    }

   
    public void updateView(){
        view.printStudentDetails(model.getId(), model.getName(), model.getAddress());
    }
}
