/**********************************************************************
* Name: Sarika D.
* Project 5: Geometry
* Date: 9/22/2025
* Description
* This program demonstrates static methods. In this program we write
* several methods to solve various geometric equations. Methods allow us to
* use code multiple times without repeating it, saving space and time...
*********************************************************************/


import java.util.Scanner;
public class Geometry
{
    public static void main(String[] args)
    {
        int choice; // The user's choice
        double value = 0; // The method's return value
        char letter; // The user's Y or N decision
        double radius; // The radius of the circle
        double length; // The length of the rectangle
        double width; // The width of the rectangle
        double height; // The height of the triangle
        double base; // The base of the triangle
        double side1; // The first side of the triangle
        double side2; // The second side of the triangle
        double side3; // The third side of the triangle
        // Create a scanner object to read from the keyboard
        Scanner keyboard = new Scanner(System.in);
        // The do loop allows the menu to be displayed first
        do
        {
        // TASK #1 Call the printMenu method
        printMenu();
        choice = keyboard.nextInt();
        switch (choice)
        {
        case 1:
            System.out.print("Enter the radius of " +
            "the circle: ");
            radius = keyboard.nextDouble();
            // TASK #3 Call the circleArea method and
            // store the result in the value variable
            value = circleArea(radius);
            System.out.println("The area of the " +
            "circle is " + value);
            break;
        case 2:
            System.out.print("Enter the length of " +
            "the rectangle: ");
            length = keyboard.nextDouble();
            System.out.print("Enter the width of " +
            "the rectangle: ");
            width = keyboard.nextDouble();
            // TASK #3 Call the rectangleArea method and
            // store the result in the value variable
            value = rectangleArea(length, width);
            System.out.println("The area of the " +
            "rectangle is " + value);
            break;
        case 3:
            System.out.print("Enter the height of " +
            "the triangle: ");
            height = keyboard.nextDouble();
            System.out.print("Enter the base of " +
            "the triangle: ");
            base = keyboard.nextDouble();
            // TASK #3 Call the triangleArea method and
            // store the result in the value variable
            value = triangleArea(base, height);
            System.out.println("The area of the " +
            "triangle is " + value);
            break;
        case 4:
            System.out.print("Enter the radius of " +
            "the circle: ");
            radius = keyboard.nextDouble();
            // TASK #3 Call the circumference method and
            // store the result in the value variable
            value = circleCircumference(radius);
            System.out.println("The circumference " +
            "of the circle is " +
            value);
            break;
        case 5:
            System.out.print("Enter the length of " +
            "the rectangle: ");
            length = keyboard.nextDouble();
            System.out.print("Enter the width of " +
            "the rectangle: ");
            width = keyboard.nextDouble();
            // TASK #3 Call the perimeter method and
            // store the result in the value variable
            value = rectanglePerimeter(length, width);
            System.out.println("The perimeter of " +
            "the rectangle is " +
            value);
            break;
        case 6:
            System.out.print("Enter the length of " +
            "side 1 of the " +
            "triangle: ");
            side1 = keyboard.nextDouble();
            System.out.print("Enter the length of " +
            "side 2 of the " +
            "triangle: ");
            side2 = keyboard.nextDouble();
            System.out.print("Enter the length of " +
            "side 3 of the " +
            "triangle: ");
            side3 = keyboard.nextDouble();
            // TASK #3 Call the perimeter method and
            // store the result in the value variable
            value = trianglePerimeter(side1, side2, side3);
            System.out.println("The perimeter of " +
            "the triangle is " +
            value);
            break;
        default:
            System.out.println("You did not enter " +
            "a valid choice.");
            }
            keyboard.nextLine(); // Consume the new line
            System.out.println("Do you want to exit " +
            "the program (Y/N)?: ");
            String answer = keyboard.nextLine();
            letter = answer.charAt(0);
        } while(letter != 'Y' && letter != 'y');
    }
    // TASK #1 Create the printMenu method here
    public static void printMenu(){
        // printing out the display menu for the user to see options
        System.out.println("This is a geometry calculator \nChoose what you would like to calculate:");
        System.out.println("1. Find the area of a circle\r\n" + //
                    "2. Find the area of a rectangle\r\n" + //
                    "3. Find the area of a triangle\r\n" + //
                    "4. Find the circumference of a circle\r\n" + //
                    "5. Find the perimeter of a rectangle\r\n" + //
                    "6. Find the perimeter of a triangle\r\n" + //
                    "Enter the number of your choice:\r\n"  
                    );
    }
    /**
    * This function calculates the area of a circle
    *
    * @param  radius the radius of the circle we want to calculate area of
    * @return area of the circle
    */
    public static double circleArea(double radius){
        // area = r^2 * pi
        double area = radius * radius * 3.14;
        return  area;
    }

    /**
    * This function calculates the area of a rectangle
    *
    * @param  length the length of the rectangle
    * @param  width the width of the rectangle
    * @return area of the rectangle
    */
    public static double rectangleArea(double length, double width){
        // area of rectangle is length * width
        double area = length * width;
        return  area;
    }

    /**
    * This function calculates the area of a triangle
    *
    * @param  base the length of the rectangle
    * @param  height the width of the rectangle
    * @return area of the triangle
    */
    public static double triangleArea(double base, double height){
        // area of a triangle is (1/2)b*h
        double area = (0.5)*base*height;
        return area;
    }
    
    /**
    * This function calculates the circumference of a circle
    *
    * @param  radius the radius of the circle we want to calculate circumference of
    * @return circumference of the circle
    */
    public static double circleCircumference(double radius){
        // circumference is 2*pi*r
        double c = 2 * 3.14 * radius;
        return c;
    }
    /**
    * This function calculates the perimeter of a rectangle
    *
    * @param  length the length of the rectangle
    * @param  width the width of the rectangle
    * @return perimeter of the rectangle
    */
    public static double rectanglePerimeter(double length, double width){
        //the perimeter is 2l + 2W
        double perimeter = length*2 + width*2;
        return perimeter;
    }
    /**
    * This function calculates the perimeter of a rectangle
    *
    * @param  side1 the length of side of triangle
    * @param  side2 the length of side of triangle
    * @param  side3 the length of side of triangle
    * @return perimeter of triangle
    */
    public static double trianglePerimeter(double length1, double length2, double length3){
        //the perimeter is all the sides of the trianle added together
        double perimeter = length1 + length2 + length3;
        return perimeter;
    }

}
