public class DAY03 {
    public static void main(String[] args) {
        System.out.println("We are tackeling java data types");
    
    /*
     Java Primitive Data Types:

     byte   -> 1 byte,   range: -128 to 127
            (Good for small numbers, saves memory)

     short  -> 2 bytes,  range: -32,768 to 32,767
            (Bigger than byte, but smaller than int)

     int    -> 4 bytes,  range: -2,147,483,648 to 2,147,483,647
            (Most common type for whole numbers)

     long   -> 8 bytes,  range: very large numbers
            (Use when int is not big enough, add 'L' at the end, e.g., 10000000000L)

     float  -> 4 bytes,  ~6-7 decimal digits
            (Decimal numbers, less precise, add 'f' at the end, e.g., 3.14f)

     double -> 8 bytes,  ~15-16 decimal digits
            (Default type for decimal numbers, more precise than float)

    boolean -> 1 bit, values: true or false
            (Used for conditions, e.g., isAlive = true)

     char   -> 2 bytes, single character
            (Stores letters or symbols, e.g., 'A', '#', '9')
*/


     // You can revisit DAY01 for much simplier

     // Note that you should end the value with an "f" for floats and "d" for doubles:

     float f1 = 9.99f; // 'f' floats
     double d1 = 99.99d; // 'd' doubles

     System.out.println(f1);
     System.out.println(d1);
     

     /*----- Boolean Types -----*/

     // YES OR NO = true or false
     // ON OR OFF = true or false
     // TRUE OR FALSE = true or false

     boolean isSunny = true;
     boolean isRainy = false;

     System.out.println(isSunny); // true
     System.out.println(isRainy); // false

     /*----- Java Characters ----- */

     char myInitial = 'C';  // can be direct
     // "RED" but in ASCII HTML FORM
     char myVar1 = 82, myVar2 = 69, myVar3 = 68;

     System.out.print(myVar1);
     System.out.print(myVar2);
     System.out.println(myVar3); // Output: RED

     System.out.println(myInitial); // Output: C

 /* Non primitive types */

// Primitive = raw data (number, character, true/false).

// Non-Primitive = objects (like a box that holds data + extra features).

// String uses .length() with string = counts characters
// array uses .length without parenthesis = counts elements

// for example:

// String uses .length() with string = counts characters
String myName = "Lebron"; // count characters
System.out.println(myName); // Output: Lebron
System.out.println(myName.length()); // Output: 6

// Array uses [] to hold multiple values of same type
int [] myNumbers = {11, 12, 13, 14, 15}; 
System.out.println(myNumbers[1]); // Output: 12
System.out.println(myNumbers.length); // Output: 5











    }
}
