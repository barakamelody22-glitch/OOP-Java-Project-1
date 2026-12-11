package Week2_classes_objects.java;

public class Student {
   static String name;
    String course;
    String email;
    int ID;
    Student(String name, String course, String email, int ID){
        this.name = name;
        this.course = course;
        this.email = email;
        this.ID = ID;
    }
    void confirmID(int ID){
        if(ID == 123){
          this.ID = ID;
          System.out.println("Correct ID");

        } else {
            System.out.println("Wrong ID");
        }
    }
    void getDetails(){
        System.out.println(this.name);
        System.out.println(this.course);
        System.out.println(email);
        System.out.println(ID);
    }
    
}
