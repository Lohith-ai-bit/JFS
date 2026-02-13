import java.util.*;
import java.util.List;
class Student{
    int id;
    String name;
    int marks;
    Student(int id,String name,int marks){
        this.id=id;
        this.name=name;
        this.marks=marks;

    }
    public static void main(String[] args){
        List<Student> Students= new ArrayList<>();
        Students.add(new Student(101,"Raju",50));
        Students.add(new Student(102,"kaju bhai",90));

        for(int i=0;i<Students.size();i++){
            System.out.println();
        }
    
}
}