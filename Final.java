public class Final {

    }

    // final Keyword

Java मध्ये
    final keyword वापरून
    आपण Variable, Method
    आणि Class
    वर restrictions
    लावू शकतो.

    याचे 3
    मुख्य uses आहेत:1. final Variable 2. final Method 3. final Class

    1.
    Final Variable
    एकदा value
    assign केल्यानंतर
    ती पुन्हा
    change करता
    येत नाही.

    class Demo {
        public static void main(String[] args) {
            final int a = 10;

            a = 20; // Compilation Error
        }
    }

कारण a
    ला आधीच 10
    assign केले
    आहे.त्यामुळे पुन्हा 20
    assign करता
    येणार नाही.

    ////////////////////////////////////

    final variable declare
    करतानाच initialize
    करणे compulsory
    नाही.पण त्याला
    पहिल्यांदा value
    assign केल्यानंतर
    पुन्हा assign
    करता येत नाही.
final int a;a=10; // Valid
    // a = 20; // Compilation Error

याला Blank
    Final Variable म्हणतात.

////////////////////////////////

class Student {
    public static void main(String[] args) {
        final StringBuilder sb = new StringBuilder("Java");

        sb.append(" Developer");

        System.out.println(sb);
    }
}

    // Java Developer

    // final reference variable असल्यामुळे आपण sb ला दुसऱ्या object कडे point करू
    // शकत नाही. पण सध्याच्या object मधील data बदलू शकतो.

    उदाहरण:sb.append(" Developer"); // Valid
    sb=new StringBuilder("Python"); // Compilation Error

    //////////////////////////

    final int[] arr = { 10, 20, 30 };

    arr[0]=100;

    System.out.println(arr[0]);

    इथे दोन
    वेगळ्या गोष्टी आहेत:1.
    arr reference
    दुसऱ्या array
    कडे point
    करू शकत नाही.2.
    पण existing
    array मधील
    elements बदलू शकतो.

    म्हणून arr[0]=100
    valid आहे.

    Output:100

    /////////

    final array म्हणजे
    immutable array नाही!

    ////////////////////////////////

    final method ला Child

    class मध्ये
    Override करता
    येत नाही.

    class Parent {
            final void show() {
                System.out.println("Parent");
            }
        }

        class Child extends Parent {
            // void show() { } // Compilation Error
        }

        कारण

     final method ची
        implementation Child

        class बदलू
        शकत नाही.

///////////////////////////////

पण लक्षात ठेव:Child

        class ती
        method inherit
        करून वापरू
        शकते. फक्त override
        करू शकत नाही.

        ///////////////////////////////////////////

        प्रश्न 5—
        Final Class

        final class Parent {
                    void show() {
                        System.out.println("Hello");
                    }
                }

                class Child extends Parent {
                }

                कारण

                final class ला
                inherit करता
                येत नाही.

                final class Parent {
                        void show() {
                            System.out.println("Hello");
                        }
                    }

                    // Not allowed
                    class Child extends Parent {
}

////////////////////////////////////

final variable-

पुन्हा value
assign करता
येत नाही

final method-
Override करता
येत नाही

final class-
Inherit करता
येत नाही

/////////////////////////

final vs finally vs finalize() हे वेगवेगळे आहेत.



final हा keyword आहे.



finally हा exception handling मधील block आहे.



finalize() ही जुनी method आहे; ती deprecated आहे.