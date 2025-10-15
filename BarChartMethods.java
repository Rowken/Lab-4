import java.util.Random;

/**
 * Program Description
 * 1) Gets random generator 
 * 2) make bar chart
 * 
 * 
 * @author Rowan Cutler
 * @version v1.0
 * @since 10/14/25
   */
public class BarChartMethods{ 
    public static void main (String[] args) {
       ////vars section
int first, second, third;
////generate and assign random numbers section
Random generator = new Random();
first = generator.nextInt(1000);
second = generator.nextInt(1000);
third = generator.nextInt(1000);

////Print out numbers
System.out.println("Number 1 is: " + first);
System.out.println("Number 2 is: " + second);
System.out.println("Number 3 is: " + third);

System.out.println("");

////Bar Chart Section
System.out.println("NUMBER BAR CHART");

////first stars
System.out.print("Number 1: ");
printStars(first);
printStars(second);
printStars(third);
////end main() 
}
public static void printStars(int input) {
    if (input < 100)
        System.out.print("<100 no stars");
    else {
        for (int i=1; i<=input/100; i++)
            System.out.print("*");
    }
    System.out.println("");
}
////end printStars()

    }////end printStars()
////end Grades