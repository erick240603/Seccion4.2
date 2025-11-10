package mx.edu.itses.oracle4;
public class Oracle4 {

    public static void main(String[] args) {
        Person p1 = new Person("Pablo", 37);
        Person p2 = new Person("Juan", 15);

        if (p1.getAge() == p2.getAge()) { 
            System.out.println(p1.getName() + " is the same age as " + p2.getName());
        } else {
            System.out.println(p1.getName() + " is NOT the same age as " + p2.getName());
        }
    }

}

