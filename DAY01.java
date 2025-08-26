public class DAY01 {
// every line code must be run inside a class
// class Uppercase and lowercase has different meaning
    public static void main(String[] args) {
        // println() adds a line "break", while print() does not 
        System.out.println("Lebron"); // dont forget letters("double quotations") 
        System.out.println("James");       
        /*------- Output of Number --------*/
        System.out.println( 37 ); // Numbers, no double quotes
        System.out.println( 100 - 37 ); // mathematical calculations 100 - 37 = 63
        System.out.println("10" + 8 ); // tricky quotes in number = 108
        // This is a comment but single line
        /* This is also a comment but "Multi-line Comment" */

        /*-------- Variables ---------*/
// int                 // a box that keeps whole numbers
// double             // a box that keeps numbers with decimals
// char                // a box that a single character
// String              // a box that keeps words/text
// boolean              // a box that keeps true or false
       /*------- Other Variables --------*/
// float                     // decimal number, smaller than double
// long                      // very big whole number (example: world population)
// short                    // small whole number (example: number of chairs in a class)
// byte               // very small whole number (-128 to 127)


    /* Declaring Variables */

    int myAge = 37;
    System.out.println(myAge); // its like print("") in python

    double pi = 3.14159; // big box of decimals
    System.out.println(pi); 

    char middleInitial = 'C'; // use single quote if single char
    System.out.println(middleInitial);

    String name = "i love java"; // hold many characters 
    System.out.println(name);

    boolean iLovejava = true; // true and false always witten as lowercase
    System.out.println(iLovejava);

    /* Other Variables */

    float temperature = 36.5f; // smaller decimal but must ad the 'f' or 'F' at the end of number
    System.out.println(temperature);

    long phoneNum = 388483289431494L; // long whole number but must add 'l' or 'L' at the end of number
    System.out.println(phoneNum);

    short classroomChairs = 35; // short whole number it can be negative or positive
    short classroomStudents = 34;
    System.out.println(classroomChairs - classroomStudents + " chair"); // 1 chair
 
    byte gradeLevel = 10; // if the number is bigger than 127 or smaller than -128, it wont fit
    System.out.println("Your grade level is: " + gradeLevel + " lvl"); 


    }
}
