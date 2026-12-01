public class OOP3 {

}

/*
 * 
 * types of Constructors :
 * 
 * 1] Default Constructors
 * 2] No-Argument Constructors
 * 3] Parametrized Constructor
 * 
 * 
 * /////////////////////////////////////
 * 
 * default constructor is a constructor
 * when compiler provides it when dont write any constrcuor explicitely.
 * 
 * ///////////////////////////////////
 * 
 * "A parameterized constructor is a constructor
 * that accepts parameters
 * to initialize an object with specific values."
 * 
 * 
 * 
 * class Student{
 * 
 * String name;
 * int age;
 * 
 * Student(String n , int a)
 * {
 * name = n;
 * age = a;
 * }
 * 
 * 
 * 
 * 
 * }
 * 
 * 
 * public class Main{
 * 
 * public static void main(String[] args)
 * {
 * Student s1 = new Student("Anjali" , 25);
 * Student s2 = new Student("Priya" , 22);
 * 
 * System.out.println(s1.name);
 * System.out.println(s2.name);
 * 
 * 
 * }
 * 
 * }
 * 
 * //Anjali
 * //Priya
 * 
 * //प्रत्येक object ला वेगवेगळ्या values initialize करता येतात.
 * 
 * 
 * Default Constructor: Compiler automatically provides it only
 * when we don't write any constructor in our class.
 * 
 * No-Argument Constructor: A constructor written by the programmer
 * that does not accept any parameters.
 * 
 * ///////////////////////////////////////////
 * 
 * class Student
 * {
 * //No-Argument constructor
 * Student()
 * {
 * System.out.println("Student created");
 * 
 * }
 * 
 * }
 * 
 * 
 * 
 * class Student {
 * 
 * // No-Argument Constructor
 * Student() {
 * System.out.println("Student created");
 * }
 * }
 * 
 * इथे आपण स्वतः constructor लिहिला आहे, म्हणून तो No-Argument Constructor आहे,
 * 
 * 
 * 
 * एका class मध्ये आपण Parameterized Constructor लिहिला, तर compiler
 * automatically Default Constructor provide करतो का?
 * 
 * Why?
 * 
 * Answer: No. If we define a parameterized constructor, the compiler does not
 * provide a default constructor automatically.
 * 
 * Example:
 * class Student {
 * 
 * Student(String name) {
 * System.out.println(name);
 * }
 * }
 * 
 * 
 * आता new Student() केल्यास compilation error येईल, कारण no-argument
 * constructor उपलब्ध नाही.
 * जर दोन्ही constructors हवेत, तर दोन्ही manually define करावे लागतील.
 * 
 * 
 * //////////////////////////////////////////
 * 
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
