import java.util.Scanner;
/**
 * Program Description
 * 1) Gets input
 * 2) Uses for statement to loop through number based on input
 * 3) as it loops it makes stars and space creating a shape with the width
 * 
 * @author Rowan Cutler
 * @version v1.0
 * @since 10/13/25
 */

public class Stars{ 
    public static void main (String args[]){
  ////vars section
  int width, line, spaces, stars;
  Scanner keyboard = new Scanner(System.in);
  System.out.print("Enter max width for diamond: ");
  width= keyboard.nextInt();
  if(width%2==0)
    width++;
  ////top half section
  for (line=1, spaces=width/2;line<=width/2+1;line++, spaces--) { ////how many lines should be based on width
    for (int i=1;i<=spaces;i++) { //this is for spaces
      System.out.print(" ");
    }
    for (stars=1;stars<=line*2-1;stars++) { //this is for stars
      System.out.print("*");
    }
    System.out.println(""); //this gets to next line
  }
  ////bottom half
  for (line=width/2, spaces=1;line>0; line--, spaces++) { //lines start one less than largest line in top half, go down, based on
    for (int i=1;i<=spaces; i++) {//this is for spaces
      System.out.print(" ");
    }
    for (stars=1;stars<=line*2-1;stars++) {//this is for stars
      System.out.print("*");
    }
    System.out.println(""); //this gets to next line
  }
} //end main()

} ////end class