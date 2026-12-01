public class OOP1 {

    public static void main(String[] args) {
        Student s1 = new Student();

        s1.name = "Anjali";
        s1.age = 25;

        System.out.println(s1.name);
        System.out.println(s1.age);

        s1.study();

    }

}

class Student {

    String name;
    String age;

    void study() {
        System.out.println("Student is studying");
    }

}

// Object-Oriented Programming (OOP)
/*
 * 
 * 
 * Class and Object
 * Constructor
 * this and super keywords
 * Inheritance
 * Polymorphism – Overloading and Overriding
 * Encapsulation
 * Abstraction
 * Interface vs Abstract Class
 * Static and Final keywords
 * 
 * //////////////////////////////
 * 
 * 
 * Class म्हणजे काय?
 * 
 * Class म्हणजे object तयार करण्यासाठीचा blueprint.
 * 
 * ///////////////////////////////////////
 * 
 * Object म्हणजे काय?
 * 
 * Object म्हणजे class चा instance. त्याला state (data) आणि behavior (methods)
 * असतात.
 * 
 * 
 * ///////////////////////////////////////
 * 
 * Student काय आहे आणि s1 काय आहे?
 * 
 * "Student is a class, and
 * s1 is a reference variable that refers to an object of the Student class."
 * 
 * //////////////////////////////////////////
 * 
 * Student s1 = new Student(); // Object 1
 * Student s2 = new Student(); // Object 2
 * 
 * 
 */