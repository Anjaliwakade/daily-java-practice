public class OOP4 {

}

/*
 * 
 * this Keyword
 * 
 * 
 * this refers to the current object.
 * 
 * class Student
 * {
 * 
 * String name;
 * 
 * Student(String name)
 * {
 * this.name = name;
 * 
 * }
 * 
 * }
 * 
 * 
 * this.name → current object's instance variable.
 * 
 * name -> Constructor Parameter.
 * 
 * 
 * Student(String name) {
 * name = name;
 * }
 * 
 * 
 * तर instance variable initialize होणार नाही. कारण दोन्ही बाजूंचं name हे
 * constructor parameter दर्शवतं.
 * 
 * /////////////////////////////
 * 
 * म्हणून योग्य code:
 * Student(String name) {
 * this.name = name;
 * }
 * 
 * 
 * 
 * Java मध्ये this keyword चे 4 important uses
 * 
 * ///////////////////////////////////
 * 1] Current class instance variable access करणे
 * 
 * this.name = name;
 * 
 * Instance variable आणि local variable मधला फरक ओळखण्यासाठी.
 * 
 * ////////////////////////////////////////
 * 
 * 2] Current class method call करणे
 * 
 * class Student
 * {
 * 
 * void study()
 * {
 * System.out.println("Studying");
 * 
 * }
 * 
 * void display()
 * {
 * this.study();
 * }
 * 
 * }
 * 
 * 
 * ///////////////////////////////////////
 * 
 * 
 * 
 * 3] Current class constructor call करणे
 * 
 * class Student
 * {
 * Student(){
 * this("Anjali");
 * }
 * 
 * Student(String name)
 * {
 * System.out.prinltn(name);
 * }
 * 
 * }
 * 
 * //इथे this() दुसरा constructor call करतो.
 * 
 * Important: this() must be the first statement inside a constructor.
 * 
 * ///////////////////////////////////////////
 * 
 * 4. Current object as an argument pass करणे
 * 
 * class Student{
 * void display(Student s)
 * {
 * System.out.println("Student Object received");
 * }
 * 
 * void show()
 * {
 * display(this);
 * }
 * 
 * }
 * 
 * इथे this current object argument म्हणून pass करतो.
 * 
 * this refers to the current object of the class.
 * 
 * ///////////////////////////////////////
 * 
 * 
 * ///////////////////////////////
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 */
