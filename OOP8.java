1. Abstraction म्हणजे काय?मराठीत:अनावश्यक implementation details लपवून user ला फक्त आवश्यक functionality दाखवणे म्हणजे Abstraction.

उदाहरण:आपण ATM मधून पैसे काढतो.-ATM मध्ये PIN टाकतो.-Amount enter करतो.-पैसे मिळतात.पण ATM च्या आत पैसे कसे verify होतात,database कसा update होतो,हे आपल्याला माहीत असण्याची गरज नसते.

"Abstraction is an OOP concept that hides implementation details and shows only essential functionality to the user."

2. Java मध्ये Abstraction कशी achieve करतात?Java मध्ये दोन मार्ग आहेत:1. Abstract Class 2. Interface

//////////////////////////////
3. Abstract Class म्हणजे काय?

ज्या
class ला
abstract keyword वापरून
declare करतो
तिला Abstract
Class म्हणतात.

abstract class Animal{

    abstract void sound();

    void eat()
    {
        System.out.println("Animal is eating");
    }
}

    इथे दोन
    प्रकारच्या methods आहेत:

    1.
    Abstract Method:

    abstract void sound();// declaration without implemenation.

    // Method ला body नसते.
    // फक्त declaration असते.
    // Child class ने ती implement करणे आवश्यक असते, अन्यथा child class सुद्धा
    // abstract असावी लागते.

    ////////////////////////////////

    2.

   Concrete Method

    void eat() {
        System.out.println("Animal is eating");
}

-

Method ला
body असते.-
Implementation दिलेले
असते.

//////////////////////////////

        Abstract Class
चे Object
बनवता येते का?

नाही!
Animal obj = new Animal(); // Compilation Error

//////////////////////////////

पण Abstract
Class चा
reference वापरून
Child Object
बनवू शकतो.

//////////////////////////////


पण Abstract Class चा reference वापरून Child Object बनवू शकतो.


abstract class Animal {

    abstract void sound();

    void eat() {
        System.out.println("Animal is eating");
    }
}


class Dog extends Animal{

    @Override
    void sound()
    {
       System.out.println("Dog barks"); 
    }
}

public class Main{

    public static void main(String[] args)
    {
        Animal aobj = new Dog();

        obj.sound();
        obj.eat();
    }
}

//Dog barks
//Animal is eating

///////////////////////////////

Abstract class मध्ये दोन्ही प्रकारच्या methods असू शकतात.
abstract class Animal {

    abstract void sound();  // Abstract method

    void eat() {             // Concrete method
        System.out.println("Animal eats food");
    }
}


याशिवाय Abstract class मध्ये:
- Constructors असू शकतात.
- Instance variables असू शकतात.
- Static methods असू शकतात.
- Final methods असू शकतात.

//////////////////////////////

जेव्हा आपण new Car() करतो:
1. सर्वात आधी Parent class (Vehicle) चा constructor execute होतो.
2. त्यानंतर Child class (Car) चा constructor execute होतो.
कारण Child constructor मध्ये compiler implicitly super() call करतो.

.................................

abstract method → Child class ने implementation द्यायचे.



final method → Child class override करू शकत नाही.



Abstract class मध्ये दोन्ही प्रकारच्या methods असू शकतात.



abstract final void show(); ❌ हे allowed नाही. कारण abstract method implement करायची असते, तर final method override करता येत नाही.

//////////////////////////////////////


