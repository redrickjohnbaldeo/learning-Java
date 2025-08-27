public class DAY02 {
    
    public static void main(String[] args) {
        System.out.println("We will tackle for today is VARIABLE");

        /* Declaring many variables */

    int o = 5;
    int p = 6;
    int q = 7;
    System.out.println(o + p + q);

        /* simple form */
    
    int x = 5, y = 6, z = 50;
    System.out.println(x + y + z);

    /* One Value to Multiple Variables */

    int a, b, c, d, e, f, g;        // Create 7 variables
    a = b = c = d = e = f = g = 50; // Give ALL of them the value 50
    System.out.println(a + b + c + d + e + f + g); // total = 350

    /* Java is sensitive programming language */
    // You cannot declare the same variable name twice in the same scope.
    // it must be unique name
    // Example:
    // int age = 20;  
    // int age = 30; // ERROR! age already declared


    /*----Identifiers------ */
    // in naming variabe starts with lowercase, use camelCase
    // example: lebronJames, firstName
    // Use lowercase first for normal variables.
    // Use uppercase only for constants (fixed values).

    int metersPerSecond = 5; // Good, easy to understand
    System.out.println(metersPerSecond + " m/s");
     
    int m = 60;  // Ok, but not easy to understand
    System.out.println(m);

    /* Java Constant (Final) */

    // A constant is a variable whose value cannot be changed after it’s given. In Java, use keyword "final" to make variable constant which means read-only.

    final int ELECTRIC_FORCE = 50; // for values that never change
    final float ELECTRIC_CHARGE = 8.99f; 

    float result = ELECTRIC_FORCE / ELECTRIC_CHARGE;

    System.out.println("Electric Field: " + result);

    /* Java variables real-life examples */

    // Pythagorean theorem formula:c^2 = √ a^2 + b^2 

    double A2 = 10;
    double B2 = 5;

    double c2 = Math.sqrt((A2 * A2) + (B2 * B2));

    System.out.println("Hypotenuse: " + c2);


    /* Track items we have in our storage box (this challenge is from codedex java) */

    // Living Room has 10 items
    // Master Bedroom has 40 items 
    // Bathroom has 15 items 

    // use to print statements to show your results
    // add each to calculate the total = 65

    int livingRoom = 10;
    int masterBedroom = 40;
    int bathRoom = 15;
    
    System.out.println(livingRoom);
    System.out.println(masterBedroom);
    System.out.println(bathRoom);

    System.out.println("Total items: " + ( livingRoom + masterBedroom + bathRoom)); // Total items: 65

    /*----solving the area----- */

    // Create integer variables
    int length = 7;
    int width = 6;
    int area;

    // Calculate the area of a rectangle
    area = length * width;

    // Print variables
    System.out.println("Length is: " + length);
    System.out.println("Width is: " + width);
    System.out.println("Area of the rectangle is: " + area);


    }
}
