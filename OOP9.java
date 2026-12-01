//Interface म्हणजे काय?

Interface म्हणजे एक contract(करार)आहे.

Interface म्हणजे एक contract(करार)आहे.

तो सांगतो की एखाद्या
class ने
कोणत्या methods
implement करायला हव्यात;
पण त्या
methods कशा
काम करतील हे

class ठरवते.

Real-world example समजा,
आपल्याकडे एक Payment

interface आहे.

त्यात pay() method आहे.
- Google Pay स्वतःची payment implementation देईल.
- PhonePe स्वतःची payment implementation देईल.
- Amazon Pay स्वतःची payment implementation देईल.

सर्वजण एकच contract follow करतात, पण implementation वेगवेगळे असते.



1. Interface कसे तयार करतात?

interface keyword वापरतात.
interface Payment {

                    void pay();
                }

                महत्त्वाचे:

                Interface मधील सामान्य
                abstract method ही implicitly

                public abstract असते.


म्हणजे:
void pay();

                हे internally
              असे समजले जाते:

                public abstract void pay();

                ///////////////////////

                2.

                Class Interface
                implement कशी करते?
                Class सोबत implements
                keyword वापरतात.

                interface Payment {

                    void pay();
                }

                class GooglePay implements Payment {

                    @Override
                    public void pay() {
                        System.out.println("Payment using Google Pay");
                    }
                }

                class PhonePe implements Payment {

                    @Override
                    public void pay() {
                        System.out.println("Payment using PhonePe");
                    }
                }

                public class Main {

                    public static void main(String[] args) {

                        Payment p = new GooglePay();
                        p.pay();

                        p = new PhonePe();
                        p.pay();
                    }
                }

                // Payment using Google Pay
Payment using
                PhonePe

                /////////////////////////////////////

                इथे 3
                गोष्टी लक्षात
                ठेव


Interface ला class implements
                करते.
Interface मधील
                abstract methods implement करताना
                public वापरणे आवश्यक
                आहे.Interface चा
             direct object
                बनवता येत
                नाही.

                //////////////////////////////////

                // Interface मधील सामान्य abstract method implicitly public abstract असते.

                        Class Dog implements Animal
                {
                }

                ///////////////////////////////////////////

                ///////////////////////////////////////////
                public class OOP9 {

                }

                Java मध्ये एक

                class multiple
                interfaces implement
                करू शकते.
                यामुळे Java
                मध्ये Multiple
                Inheritance through
                Interfaces शक्य होते.

                interface Camera {
                        void takePhoto();
                    }

                    interface MusicPlayer {
                        void playMusic();
                    }

                    class Smartphone implements Camera, MusicPlayer {

                        @Override
                        public void takePhoto() {
                            System.out.println("Taking Photo");
                        }

                        @Override
                        public void playMusic() {
                            System.out.println("Playing Music");
                        }
                    }

                    ////////////////////////////////////////

                    इथे Smartphone

                    class दोन
                    interfaces implement करते.

                    Output:
                    Taking Photo
Playing Music

////////////////////////////////////
Interface मध्ये
                    variable declare
                    केला तर
                    त्याला कोणते
                    modifiers automatically मिळतात?

                    public static final

                    //////////////////////////////////////

                    public–
                    कुठूनही access
                    करू शकतो.static–
                    Interface च्या
                    नावाने access
                    करू शकतो.final–
                    Value बदलता
                    येत नाही.

Interface methods→सामान्यतः
                    public abstract Interface variables→
                    public static final

                    /////////////////////////////////////////////

                    Interface मध्ये
                constructor नसतो.
असं का?
                    Constructor चा
               उपयोग object
                    initialize करण्यासाठी
                    होतो.पण Interface
                    चा direct
                    object बनवता
                    येत नाही.

                    म्हणून Interface
                 मध्ये constructor
                    declare करता
                    येत नाही.

                    ///////////////////////////

                    Java मध्ये
           एक Interface
                    दुसरे Interface extends
                    keyword वापरून
                    inherit करू शकते.

                    interface Animal {
                            void eat();
                        }

                        interface Dog extends Animal {
                            void bark();
                        }

                        class Puppy implements Dog {

                            @Override
                            public void eat() {
                                System.out.println("Puppy eats");
                            }

                            @Override
                            public void bark() {
                                System.out.println("Puppy barks");
                            }
                        }

                        /////////////////////////////////////

                        Java मध्ये
           एक Interface
                        multiple interfaces
                        extend करू शकते.

                        interface Camera {
                            void takePhoto();
                        }

                        interface Music {
                            void playMusic();
                        }

                        interface Smartphone extends Camera, Music {
                            void call();
}

/////////////////////////////////////

एक Class
multiple Interfaces
implement करू
शकते.

        एक Interface
multiple Interfaces
extend करू
शकते.

        एक Class
multiple Classes
extend करू
शकत नाही.

//////////////////////////////////////////////

Abstract class:

1]class extends it 2]
constructor allow 3]
Instance variable allow 4]
abstract and concrete
methods are allowed.

Interface:

1]class implements it.2]
constructor not allow 3]variables public static final.4]Abstract,default,static,private methods

///////////////////////////////////////////
