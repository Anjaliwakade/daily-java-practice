
//Polymorphism

// Method Overloading

in same
class same
method name
with diffrent parameters

class Calculator {

        int add(int a, int b) {
            return a + b;
        }

        int add(int a, int b, int c) {
            return a + b + c;
        }
    }

    /////////////////////////

    Java मध्ये
    Method Overloading
    करण्याचे कोणते
    तीन ways आहेत?

Method Overloading चे 3 ways 1.
    Number of parameters–
    Parameters ची
    संख्या वेगळी असणे.

    Examples 1.
    Number of parameters

    void add(int a, int b) {
    }

    void add(int a, int b, int c) {
    }

    /////////////////////////////

    2.

    Data types
    of parameters–
    Parameters चे
    data types
    वेगळे असणे.

void display(int a) { }

    void display(String a) {
    }

    3.

    Order of parameters–
    Parameters चा
    order वेगळा असणे.

    void show(int a, String b) {
    }

    void show(String a, int b) {
    }

    ///////////////////////////////

    Compiler arguments
    च्या data
    types नुसार
    योग्य method
    निवडतो. याला Compile-
    time Polymorphism
    किंवा Static
    Polymorphism म्हणतात.

    ////////////////////////////

    public class OOP7 {

    }

    पण

float argument असूनही
double method
का call होते?
Code मध्ये:t.display(10.5f);

    -10.5f हा
float value आहे.-
Java मध्ये
    float automatically
double मध्ये
convert होऊ शकतो.-
    याला Widening
    Primitive Conversion
    म्हणतात.

            Java method
overloading मध्ये
    compiler सर्वात
specific applicable
method निवडण्याचा
प्रयत्न करतो.

///////////////////////////////

overload resolution मध्ये:1.
    Exact match 2.
    Primitive widening 3. Autoboxing 4.
    Varargs

    Priority Conversion 1
    Exact Match 2
    Primitive Widening 3 Autoboxing 4
    Varargs

    ////////////////////////

    Next Concept:
    Method Overriding

When a child

    class provides
 its own
    implementation of
    a method
    already defined
    in the parent class,
    it is
    called Method Overriding.

    //////////////////////////////

    class Animal {

            void sound() {
                System.out.println("Animal makes sound");
            }
        }

Class Dog extends Animal
{

        @Override
        void sound() {
            Sysdtem.out.println("Dog barks");
        }
    }

    ////////////////////////////////////

    Method overloading
    and method
    overriding are
    two types
    of polymorphism
    in Java.

    **
    Method Overloading**
    is compile-
    time polymorphism.
    It occurs
    when multiple
    methods have
    the same
    name but
    different parameters.
    We can
    achieve it
    by changing
    the number, data types,
    or order
    of parameters.

    **
    Method Overriding**
    is runtime
    polymorphism.It occurs
    when a child

    class provides
    its own
    implementation of
    a method
    already defined
    in the parent class.
    It requires inheritance,
    and we
    commonly use the`@Override` annotation.


///////////////////////////////////////////////

class Parent {

    void show() {
        System.out.println("Parent");
    }
}

        class Child extends Parent {

            @Override
            void show() {
                System.out.println("Child");
            }
        }

        public class Main {

            public static void main(String[] args) {

                Parent obj = new Child();

                obj.show();
            }
        }

        कारण Parent obj=new Child();मध्ये:-
Reference type:Parent-
Actual object type:
Child
obj.show()
call केल्यावर
        Java runtime
ला actual
object Child
        दिसतो.त्यामुळे Child
मधील overridden
method execute
होते.

याला Runtime Polymorphism/
Dynamic Method
Dispatch म्हणतात.

        ///////////////////////////////////////////////////

        Parent obj = new Child();obj.display();

        थे obj
        चा reference
        type Parent आहे.display()
        method फक्त Child

        class मध्ये आहे, Parent मध्ये नाही.

Java compile time ला reference type तपासतो. त्यामुळे obj.display() ला परवानगी मिळत नाही.

लक्षात ठेव:
- कोणते methods access करू शकतो → Reference type ठरवतो.
- Overridden method पैकी कोणता execute होतो → Actual object type ठरवतो.

///////////////////////////////

Covariant Return Type



class Animal {}

class Dog extends Animal {}

class Parent {
    Animal getObject() {
        return new Animal();
    }
}

class Child extends Parent {
    @Override
    Dog getObject() {
        return new Dog();
    }
}


///////////////////////


Parent class मध्ये:
Animal getObject() {
    return new Animal();
}

Child class मध्ये:
@Override
Dog getObject() {
    return new Dog();
}

इथे Dog extends Animal आहे.

म्हणजे Dog हा Animal चाच प्रकार आहे. त्यामुळे overriding करताना Child class मध्ये Parent पेक्षा अधिक specific return type देता येतो.


"Covariant return type allows an overriding method in a child class to return a subtype of the return type declared in the parent class."


////////////////////////////////////////////////

जर Parent method चा return type Dog असेल आणि Child method चा return type Animal असेल, तर काय होईल?

B. Compilation Error


कारण Animal हा Dog चा parent आहे. Overriding मध्ये return type अधिक general करता येत नाही.
////////////////////////////////////

Instance methods मध्ये overriding होते आणि runtime object type नुसार method execute होते.



Static methods class शी संबंधित असतात, object शी नाहीत.



Static method कोणती call होईल हे reference च्या class type नुसार ठरते. याला Method Hiding म्हणतात.

////////////////////////////////////////

