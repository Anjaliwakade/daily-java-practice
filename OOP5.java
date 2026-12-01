public class OOP5 {

}

/*
 * 
 * super Keyword
 * 
 * 
 * //super Keyword is used to refer to the immediate parent class object.
 * 
 * 
 * 3 important uses :
 * 
 * 1] Parent class variable access करणे
 * 
 * class Parent
 * {
 * String name = "Parent";
 * 
 * }
 * class childs extends parent
 * {
 * String name = "Child";
 * void display()
 * {
 * System.lout.println(super.name);
 * }
 * }
 * 
 * // Parent
 * 
 * //////////////////////////////////
 * 
 * 2] 2. Parent class method call करणे
 * 
 * 
 * class Parent
 * {
 * void show()
 * {
 * System.out.println("Parent Method");
 * 
 * }
 * 
 * 
 * 
 * }
 * 
 * class child extends Parent
 * {
 * void show()
 * {
 * System.out.println("Child method");
 * 
 * }
 * 
 * void display()
 * {
 * super.show();
 * }
 * 
 * }
 * 
 * 
 * // Parent Method
 * 
 * //////////////////////////////
 * 
 * 3] Parent class constructor call करणे
 * 
 * class Parent{
 * 
 * parent()
 * {
 * System.out.println("Parent Constructor");
 * 
 * }
 * 
 * }
 * 
 * class Child extends Parent
 * {
 * child()
 * {
 * super();
 * System.out.println("Child constructors");
 * 
 * }
 * 
 * }
 * 
 * 
 */

class Parent {
    Parent() {
        System.out.println("Parent Constructor");
    }
}

class Child extends Parent {
    Child() {
        super();
        System.out.println("Child Constructor");
    }}

Parent Constructor
    Child Constructor

    ///////////////////////////////////////////

    super()
    must be
    the first
    statement inside
    a constructor.

    /////////////////////////////////

    this:

    1]
   Refers to
    current object 2]
    Accesses current

    class varibles.3]
    Calls current

    class methods 4]this()
    calls current

    class constructor.

    /////////////////////////////////

    super:

    1]
    Refers to
    immediate Parent class.2]
    Accesses Parent

    class varibles.3]
    calls Parent

    class methods 4]super()
    calls parent

    class constructor.



//"this keyword refers to the current class object, whereas super keyword is used to access the immediate parent class members and constructor."

class Parent{

    int x = 10;
}

class Child extends Parent{

    int x = 20;

    void display()
    {
        System.out.println(this.x);
        System.out.println(this.y);
    }
}


20
10


this.x → Current class (Child) variable = 20



super.x → Parent class (Parent) variable = 10

///////////////////////////


////////////////////////////////