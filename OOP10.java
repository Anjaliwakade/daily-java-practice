public class OOP10 {

    }

    1.
   Encapsulation म्हणजे काय?मराठीत:

    Data (variables) आणि त्यावर काम करणाऱ्या methods यांना 
एका class मध्ये एकत्र ठेवणे आणि data ला direct access पासून सुरक्षित ठेवणे म्हणजे Encapsulation.

/////////////////////////////////////////

याला Data Hiding सुद्धा म्हणतात, पण दोन्ही अगदी समान नाहीत. Data Hiding हा Encapsulation चा एक महत्त्वाचा भाग आहे.

///////////////////////////////////

Real-world example – Bank Account
समजा, तुझ्या bank account मध्ये ₹50,000 balance आहे.

तुला कोणीही direct balance बदलता कामा नये.

account.balance = -50000;



ava मध्ये Encapsulation कसे achieve करतात?
दोन महत्त्वाच्या गोष्टी:
1. Variables private declare करायचे.
2. त्या variables ला access करण्यासाठी public Getter आणि Setter methods द्यायच्या.

//////////////////////////


Class BankAccount{

    private double balance;

    public void setBalance(double balance)
    {
        if(balance > 0)
        {
            this.balance = balance;
        }
        else{
            System.out.println("Invalid Balance");
        }
    }

    public double getBalance(){
        return balance;
    }
}

public class Main{

    public static void main(String[] args)
    {
        BankAccount account = new BankAccount();
        account.setBalance(50000);

        System.out.println(account.getBalance());
    }
}

//50000.0

//step 1 : 

BankAccount account = new BankAccount();
Object तयार झाला.


Step 2:

account.setBalance(50000);



Setter call झाली आणि 50000 ही value

    private variable मध्ये
    assign झाली.

    //////////////////////////////////

    Step 3:

    account.getBalance();

Getter ने balance return
    केला.

    /////////////////////////////

            Getter आणि
    Setter म्हणजे काय?

    Getter-
    Private variable
    ची value
    मिळवणे
Settter-
    Private variable
    ची value
    update करणे

    //////////////////////////////

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    //////////////////////////////

    class Student {

        private int age = 25;
    }

    public class Main {

        public static void main(String[] args) {
            Student s = new Student();
            System.out.println(s.age);
        }
    }

    // C. Compilation Error

कारण age
    हा variable private आहे.

    private int age = 25;

Java मध्ये
    private members फक्त त्याच

    class च्या
    आत access
    करता येतात.
    Main ही वेगळी

    class असल्यामुळे:

    System.out.println(s.age); // Compilation Error

    //////////////////////////////////

    // Getter वापरणे

    class Student {

                private int age = 25;
                private String name = "Anjali";

                public int getAge() {
                    return age;
                }

                public String getname() {
                    return name;
                }

                //
            }

            public class Main {

                public static void main(String[] args) {
                    Student s = new Student();
                    System.out.println(s.getAge());
                    System.out.println(s.getname());
                }
            }

            ////////////////////////////

            class Student {

                private int age = 20;

                public void setAge(int age) {
                    if (age >= 18) {
                        this.age = age;
                    }
                }

                public int getAge() {
                    return age;
                }
            }

            public class Main {
                public static void main(String[] args) {

                    Student s = new Student();

                    s.setAge(15);

                    System.out.println(s.getAge());
                }
            }

            // 20

            /////////////////////////////////

            Encapsulation म्हणजे
            data आणि
            methods एकत्र ठेवणे;
            Data Hiding
            म्हणजे data
            चा direct
            access restrict करणे.

            /////////////////////////////////////

            "Encapsulation is the process of wrapping data and methods into a single unit. Data hiding restricts direct access to the data using access modifiers like private."

            //////////////////////////////////

            class Employee {

                private String name = "Anjali";

                public void setName(String name) {

                    name = name;
                }

                public String getName() {
                    return name;
                }
            }

            public class Main {

                public static void main(String[] args) {
                    Employee e = new Employee();

                    e.setName("Priya");

                    System.out.println(e.getName());

                }
            }

            // Anjali because there is this.name is not written in setter method

            इथे दोन्ही
           name हे
            method parameter
            ला refer
            करतात.

                    जर असं
       लिहिलं असतं:

public void setName(String name) {
    this.name = name;
}

            तर:-this.name=

            Instance variable-name=
         Method parameter
आता instance variable"Priya"
            झाला असता.

            ///////////////////////////////

            Getter:जेव्हा
            private variable ची
            value read/access करायची असेल.

            Setter:जेव्हा
            private variable ची
            value update
            करायची असेल.

            class BankAccount {

                private double balance = 50000;

    public double getBalance()
    {
        return balance;
    }
}

थे आपण
फक्त Getter
दिला आहे.
कारण balance
पाहता येईल, पण
direct update
करता येणार
नाही.

याला Read-
only access
म्हणता येते.

///////////////////////////

Encapsulation मुळे
आपण data
कोण access
करू शकतो
आणि कोण
update करू
शकतो हे
control करू शकतो
.
