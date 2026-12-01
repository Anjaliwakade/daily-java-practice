public class Strings {

    String s1 = "Java";
    String s2 = "Java";

    String s3 = new String("Java");
    String s4 = new String("Java");

    System.out.println(s1 == s2);//true
    System.out.println(s3 == s4); // false;




}

/*
 * 
 * Strings in Java
 * 
 * 
 * A String is a sequence of characters used to store text in Java. String is an
 * object of the String class.
 * 
 * String name = "Anjali";
 * 
 * 
 * String – Data type / Class
 * name – Variable
 * "Anjali" – String value
 * 
 * 
 * 
 * /////////////////////////////
 * 
 * 
 * 2. String Declaration and Initialization
 * 
 * Java मध्ये String तयार करण्याचे दोन मुख्य मार्ग आहेत.
 * 
 * 1] Using String Literal
 * 
 * String name = "Anjali";
 * 
 * String Constant Pool मध्ये object तयार होतो.
 * Same value असल्यास existing object reuse होऊ शकतो.
 * 
 * //////////////////////////
 * 
 * 2. Using new Keyword
 * 
 * String name = new String("Anjali");
 * 
 * Heap memory मध्ये नवीन String object तयार होतो.
 * 
 * प्रत्येक new ने नवीन object तयार होतो.
 * 
 * 
 * 
 * ///////////////////////////
 * 
 * 
 * 
 * String Literal new Keyword
 * Pool मध्ये object Heap मध्ये नवीन object
 * Memory efficient Additional object
 * Preferred approach Special cases
 * 
 * 
 * String Literal:
 * 
 * A String literal is stored in the String Constant Pool. If the same value
 * already exists in the pool, Java reuses the existing object instead of
 * creating a new one.
 * 
 * Using new keyword:
 * 
 * When we use the new keyword to create a String, Java always creates a new
 * String object in heap memory.
 * 
 * ////////////////////////////////////
 * 
 * 
 * 
 * 
 * Next Concept: String Immutability
 * What is Immutable?
 * 
 * Immutable means once an object is created, its original value cannot be
 * changed.
 * 
 * String str = "Hello";
 * str.concat(" World");
 * 
 * System.out.println(str);
 * 
 * // Hello
 * 
 * Why? Because String is immutable. concat() creates a new String; it doesn't
 * modify the original String.
 * 
 * ///////////////////////////////////////////////
 * 
 * String is immutable in Java.
 * Once a String object is created,
 * its value cannot be changed.
 * Any modification creates a new String object.
 * 
 * /////////////////////////////////////////
 * 
 * 
 * String str = "Hello";
 * str = str.concat(" World");
 * 
 * System.out.println(str);
 * 
 * //Hello World
 * 
 * इथे original object change झाला नाही. str ने नवीन String object ला refer
 * केले.
 * 
 * ////////////////////////////////////////
 * 
 * String Constant Pool (SCP)
 * 
 * String Constant Pool म्हणजे Java Heap Memory मधील एक special area
 * जिथे String literals store केले जातात.
 * 
 * String s1 = "Java";
 * String s2 = "Java";
 * 
 * String s3 = new String("Java");
 * 
 * 
 * 
 * Memory concept:
 * String Constant Pool
 * "Java"
 * One shared object
 * 
 * Heap Memory
 * new String("Java")
 * New object
 * 
 * s1 आणि s2 एकाच pooled object ला refer करतात. s3 वेगळ्या object ला refer करतो.
 * 
 * 
 * == vs .equals()
 * - == → दोन references एकाच object ला point करतात का ते check करते.
 * - .equals() → String मधील actual content compare करते.
 * 
 * //
 * 
 * String s1 = "Java";
 * String s2 = "Java";
 * String s3 = new String("Java");
 * 
 * System.out.println(s1 == s2);
 * System.out.println(s1 == s3);
 * System.out.println(s1.equals(s3));
 * 
 * //true
 * //false
 * //true
 * 
 * 
 * == compares the references of two objects. It checks whether both references
 * point to the same object.
 * 
 * 
 * 
 * .equals() compares the actual content of two String objects and returns a
 * boolean value (true or false).
 * 
 * 
 * /////////////////////////////////////
 * 
 * 
 * String s1 = new String("Java");
 * String s2 = new String("Java");
 * 
 * System.out.println(s1 == s2); //false
 * System.out.println(s1.equals(s2)); //true;
 * 
 * ////////////////////////////////////////////////
 * Important String Methods in Java
 * 
 * 
 * 1. length()
 * 
 * Returns the total number of characters in a String.
 * 
 * String str = "Anjali";
 * 
 * System.out.println(str.length());
 * 
 * 
 * 6
 * 
 * //////////////////////////
 * 
 * 2] charAt(index)
 * 
 * Returns the character at the specified index.
 * 
 * String str = "java";
 * 
 * System.out.println(str.charAt(0));
 * System.out.println(str.charAt(2));
 * 
 * J
 * V
 * 
 * String indexing starts from 0.
 * ////////////////////////////////////////
 * 
 * 3] subString()
 * 
 * Extracts a part of a String.
 * 
 * Two variations:
 * 
 * String str = "Programming";
 * System.out.println(str.subString(3));
 * System.out.println(str.subString(0 , 4));
 * 
 * ////////////////////////////////////////////
 * 
 * gramming
 * Prog
 * ///////////////////////
 * - substring(3) → index 3 to end.
 * - substring(0, 4) → index 0 to 3. Ending index 4 is excluded.
 * 
 * 
 * ////////////////////////////
 * 
 * length() → Total characters
 * 
 * 
 * 
 * charAt(index) → Character at given index
 * 
 * 
 * 
 * substring(start, end) → End index excluded.
 * 
 * /////////////////////////////////
 * 
 * 4. equalsIgnoreCase()
 * 
 * Compares two strings, ignoring uppercase and lowercase differences.
 * 
 * String s1 = "Java";
 * String s2 = "JAVA";
 * 
 * System.out.println(s1.equalsIgnoreCase(s2));
 * 
 * //true
 * 
 * ///////////////////////////////////
 * 
 * 5. contains()
 * 
 * Checks whether a String contains a specific sequence of characters.
 * 
 * String s = "Java Programming";
 * 
 * System.out.println(s.contains("Java"));
 * 
 * //true
 * 
 * ///////////////////////////////////////
 * 
 * 6. indexOf()
 * 
 * Returns the index of the first occurrence of a character or substring.
 * Returns -1 if not found.
 * 
 * String s = "Java";
 * 
 * System.out.println(s.indexOf('a'));
 * System.out.println(s.indexOf("va"));
 * System.out.println(s.indexOf('z'));
 * 
 * 
 * //1
 * //2
 * //-1
 * 
 * indexOf() returns the first matching index.
 * 
 * ////////////////////////////////////
 * 
 * 7. toUpperCase()
 * Converts all characters into uppercase.
 * 
 * String str = "java";
 * System.out.println(str.toUpperCase());
 * 
 * //JAVA
 * 
 * 
 * //////////////////////////////////
 * 
 * 8] toLowerCase()
 * Converts all characters into lowercase.
 * 
 * String str = "JAVA";
 * System.out.println(str.toLowerCase());
 * 
 * //java
 * 
 * ////////////////////////////////////////
 * 
 * trim()
 * 
 * Removes leading and trailing spaces. It does not remove spaces between words.
 * 
 * String str = " Hello Java ";
 * System.out.println(str.trim());
 * 
 * // Hello Java
 * 
 * /////////////////////////
 * 
 * replace()
 * 
 * Replaces characters or a sequence of characters with another value.
 * 
 * String str = "Java Developer";
 * 
 * System.out.println(str.replace("Java", "Spring"));
 * 
 * //Spring Developer
 * 
 * ///////////////////////////////////
 * 
 * 
 * 
 * ///////////////////////////////////////
 * 
 * 
 * 
 * 
 */