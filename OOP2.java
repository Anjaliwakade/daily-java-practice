
// Constructor

Constructor is a Special block in java
 Used to initialize an object.

 class Student{

    String name;
    int age;

    Student(){

        name = "Anjali";
        age = 25;
    }
 }

public class OOP2 {

    public static void main(String[] args)
    {
        Student s1 = new Student();

    }
    
}

/*


// Constructor : 

1] it initializes the object. 
2] Name must be same as class name 
3] no return type ,not even void 
4] it called automatically during object creation. 
5] can not be inherited

///////////////////////////

//Method

1] it performs a specific task.
2] it can have any vaild name.
3] it must have return type or void
4] called explicitly
5] can be inherited.

///////////

class Student{

   String name;
   // Constructor

   Student()
   {
   name = "Anjali";
   }

   //method 

   void study()
   {
     System.out.println("Student is studying");
   
   }

}



//////////////////////////////////////////
*/
