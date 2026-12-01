public class StringBuilder {

    public static void main(String[] args) {

    }

}

/*
 * 
 * 
 * 
 * 1. String vs StringBuilder
 * 
 * 
 * String example :
 * 
 * String str = "Hello";
 * str.concat(" World");
 * 
 * System.out.println(str); //Hello
 * 
 * 
 * 
 * StringBuilder example :
 * 
 * StringBuilder sb = new StringBuilder("Hello");
 * sb.append(" World");
 * 
 * System.out.println(sb); // Hello World
 * 
 * ////////////////////////////////////////////
 * 
 * Method Use
 * append() शेवटी text add करणे
 * insert() मध्ये text add करणे
 * delete() characters delete करणे
 * reverse() String reverse करणे
 * replace() characters replace करणे
 * capacity() किती capacity आहे ते पाहणे
 * length() सध्याची length पाहणे
 * 
 * //////////////////////////////////////////////
 * 
 * 1] What is the difference between String and StringBuilder?
 * 
 * Ans :
 * 
 * "String is immutable, whereas StringBuilder is mutable. StringBuilder is useful when we need to modify strings frequently."
 * 
 * ///////////////////////////////////////
 * 
 * 
 * append() आणि insert() यांच्यात काय फरक आहे?
 * 
 * 
 * "append() adds text at the end of the existing StringBuilder, whereas insert() adds text at a specified index."
 * 
 * 
 * 
 */
