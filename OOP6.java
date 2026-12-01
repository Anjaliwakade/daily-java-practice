// Inheritance 

/*


Inheritance is a mechanism in Java where one class acquires the properties and methods of another class.


सोप्या भाषेत: Parent class मधील variables आणि methods Child class वापरू शकतो.
*/

public class OOP6 {

    public static void main(String[] args) {
        Dog d = new Dog();

        d.eat();
        d.bark();

    }

}

class Animal {

    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {

    void bark() {
        System.out.println("Dog is barking");
    }

    }

    // Animal is eating
    // Dog is braking

    इथे Dog extends
    Animal म्हणजे Dog

    class ने Animal
    class inherit
    केली आहे.

    /////////////////////////

    Java मध्ये

    class द्वारे
    inheritance चे 3
    directly supported
    types आहेत
    आणि multiple
    inheritance सुद्धा
    interfaces द्वारे
    achieve करता येते.

    1]
    Single Inheritance:
    एक Child

    class एकाच Parent
    class ला
    inherit करते.

    class A {
                        }

                        class B extends A {
                        }

                        /////////////////////////

                        2]

                        Multilevel Inheritance

                        class A {
                        }

                        class B extends A {
                        }

                        class C extends B {
                        }

                        //////////////////////////////////

                        3]

                        Hierarchical Inheritance

                        एकाच Parent

                        class ला
                        अनेक Child
                        classes inherit करतात.

                        class A {
                            }

                            class B extends A {
                            }

                            class C extends A {
                            }

                            //////////////////////////////////

                            4.

                            Multiple Inheritance

Not supported
                            through classes
Java मध्ये
           हे interfaces
                         वापरून achieve
                            करता येते.

                            interface A {
                            }

                            interface B {
                            }

                            class C implements A, B {
                            }

                            Multiple inheritance
                     is a
                          type of
                            inheritance in
                            which a
                            single child

                            class inherits
                            from more
                            than one parent

                            class

                            Why Java doesn't
                            support multiple
                            inheritance through classes?
मुख्य कारण
           म्हणजे Diamond

                          Problem (Ambiguity).


//////////////////////////////////////////

for example : 

class A has show() method.
class B and C inherits A 
class D inherits B And C 
and b and c both have show method because both of them override A 
then d will be confused which show method will excute. 

so their will be ambiguity isuue create .


Java does not support multiple inheritance through classes to avoid ambiguity and complexity caused by the Diamond Problem. However, Java supports multiple inheritance through interfaces

///////////////////////////////////////////

Java मध्ये दोन interfaces मध्ये same default method असेल आणि एका class ने दोन्ही interfaces implement केले, तर ambiguity कशी resolve करायची?



Multiple Inheritance using Interfaces

समजा दोन interfaces मध्ये एकाच नावाची show() default method आहे.

interface A {
    default void show() {
        System.out.println("A interface");
    }
}

interface B {
    default void show() {
        System.out.println("B interface");
    }
}

class C implements A, B {

    @Override
    public void show() {
        A.super.show();
        B.super.show();
    }
}


इथे Class C ने स्वतः show() method override केली आहे.
- A.super.show() → Interface A ची method call करते.
- B.super.show() → Interface B ची method call करते.
Output:
A interface
B interface


Interview Answer
"If two interfaces contain the same default method,
 the implementing class must override that method 
 
 to resolve the ambiguity.
  We can explicitly call the required interface method 
  using InterfaceName.super.methodName()."


  /////////////////////////////////

  जर Class C ने show() method override केली नाही, तर काय होईल?

  Compilation error येईल.

कारण Class C ने दोन interfaces implement केले आहेत आणि दोन्हीमध्ये same default show() method आहे.

Compiler ला कोणती method वापरायची हे समजत नाही. त्यामुळे Class C ने स्वतः show() override करणे आवश्यक आहे.


/////////////////////////////////////////

When a child interface overrides a default method of its parent interface, the implementing class uses the child interface's implementation.



me default method in two unrelated interfaces → Class must override.



Child interface overrides parent default method → Child implementation executes.



Child interface does not override parent default method → Parent implementation executes.

///////////////////////////////////////////


"Yes, providing an overridden method in the child class can resolve the ambiguity by explicitly defining 
which implementation should be used."

//////////////////////////////////////////

Java मध्ये multiple inheritance through classes support केले असते, तरी फक्त super.show() वापरून कोणत्या parent ची method call करायची हे स्पष्ट झाले नसते.

/////////////////////////////////////////

Constructor Execution Order in Inheritance

class Parent {

    Parent() {
        System.out.println("Parent Constructor");
    }
}

class Child extends Parent {

    Child() {
        System.out.println("Child Constructor");
    }
}

public class Main {

    public static void main(String[] args) {
        Child obj = new Child();
    }
}

Parent Constructor
Child Constructor

/////////////////////////////////////////

Parent constructor आधी का execute होतो?
कारण Child object तयार होण्यापूर्वी त्याचा Parent class चा भाग initialize होणे आवश्यक असते.

Java मध्ये Child constructor मध्ये 
super() call होतो. 
आपण explicitly लिहिला नाही,
 तर compiler no-argument super() automatically insert करतो (जर accessible असेल तर).


///////////////////////////////////////////
