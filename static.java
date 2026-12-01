public class static{

}

Java static Keyword

static म्हणजे एखादी गोष्ट object ऐवजी
class शी
संबंधित असणे.

Java मध्ये
static वापरता येते:1.
Static Variable 2.
Static Method 3.
Static Block 4.
Static Nested Class

1.
Static Variable

class Student {

        int id;

        static String college = "PDEA";

        Student(int id) {
            this.id = id;
        }
    }

    Student s1 = new Student(101);
Student s2 = new Student(102);

    // Student चे 100 objects तयार केले, तर college variable च्या किती copies तयार
    // होतील?
    Ans:1
    shared copy.

    ///////////////////////////////

    class Student {
        static String college = "PDEA";

        public static void main(String[] args) {
            Student s1 = new Student();
            Student s2 = new Student();

            s1.college = "COEP";

            System.out.println(s2.college);
        }
    }

    म्हणून output
COEP येतो.

    //

    ////////////////////////////

    एक महत्त्वाची गोष्ट:
    Static variable
    access करण्याची
    recommended पद्धत म्हणजे

    class name वापरणे.

    Student.college="COEP";

///////////////////////////////////////

Static Method

    class Demo {

            int a = 10;

            static void show() {
                System.out.println(a);
            }
        }

        -

        a हा non-static variable आहे.
        तो object
        चा आहे.-

  show() ही static method आहे. ती class ची आहे.
- Static method ला object शिवाय call करता येतं.
- पण a access करण्यासाठी object आवश्यक आहे.
म्हणून static method मध्ये a direct access केल्यास compilation error येतो.


//////////////////////////////////


class Demo{

    int a = 10;

    static void show(){
        Demo d = new Demo();
        System.out.println(d.a);
    }
}

//10

////////////////////////////////////


Static variable - Directly access
Non-static variable - acess through object.
Non-static variable - access through object.
static method - we can call using class name. 

/////////////////////////////////

class Demo{

    static int a = 20;

    static void show(){
        System.out.println(a);
    }
}


//20
//

////////////////////////////////

//Static Block

Static block हा class load होताना एकदाच execute होतो.

class Demo{

    static{

        System.out.println("Static Block");
    }

    public static void main(String[] args)
    {
        System.out.println("Main Method");
    }
}



/////////////////////////
Static Block
Main Method

////////////////////////////////////////



//Static block : 

1] Class load होताना execute होतो
2] एकदाच execute होतो
3] Static initialization साठी

//////////////////////////////

// Constructor 

1] Object तयार होताना execute होतो
2] प्रत्येक object साठी execute होतो
3] Object initialization साठी

//////////////////////////////////////////

class Demo{

    static{

        System.out.println("Static");
        
    }

    Demo()
    {
        System.out.println("Constructor");
    }


    public static void main(String[] args)
    {
        Demo d1 = new Demo();
        Demo d2 = new Demo();
    }
}


Dry Run:
1. Class load झाली → Static block एकदा execute.
2. new Demo() → पहिला constructor execute.
3. new Demo() → दुसरा constructor execute.
म्हणून Static एकदा आणि Constructor दोनदा.

////////////////////////////

Static method vs Instance Method

class Demo{

    static void show(){
        System.out.println("Static method");
    }

    void Display()
    {
        System.out.println("Instance Method");
    }

    public static void main(String[] args)
    {
        show();

        Demo d = new Demo();

        d. display();
    }
}



show() — class name ने किंवा त्याच class मधून direct call करता येते.

display() — call करण्यासाठी object आवश्यक आहे.

////////////////////////////////

Static variable → एकच shared copy.



Static method → object शिवाय call करता येते.



Static method मधून non-static members direct access करता येत नाहीत.



Static block → class load होताना एकदाच execute होतो.



Constructor → प्रत्येक object तयार होताना execute होतो.

///////////////////////////////////////
