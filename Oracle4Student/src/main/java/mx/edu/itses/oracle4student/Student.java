package mx.edu.itses.oracle4student;
public class Student {
    
    String fName;
    String lName;
    int stuId;
    String stuStatus;

    public Student(String fName, String lName, int stuId, String stuStatus) {
        this.fName = fName;
        this.lName = lName;
        this.stuId = stuId;
        this.stuStatus = stuStatus;
    }
    
    public void info(){
        System.out.println("First name: " + fName + ", last name: " + lName + " ID: " + stuId + ", Status: " + stuStatus);
    }
    
}
