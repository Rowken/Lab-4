import java.util.Scanner;

/**
 * Program Description
 * 1) Gets keyboard 
 * 2) Converts temperature from celcius or farenheight
 * 3) controlled by a while
 * 
 * @author Rowan Cutler
 * @version v1.0
 * @since 10/9/25
 * 
 */

public class Temperature{  
    public static void main (String[] args){
        ////vars section
        //create vars for inputTemp, output (num with decimal), and char inputUnit
        double inputTemp, output; 
        char inputUnit;
        String another;
        //create Scanner object to read in keyboard
        Scanner keyboard = new  Scanner(System.in);
       // do{  ////create working program and then put in do-while
             //Enter msg to user something like, Enter a whole number, a space, 
                     //  and C or F (ie 100 F converts to Cels");
               do {
            System.out.print("Enter a whole number, a space, and C or F (ie 100 F converts to Cells): ");
            inputTemp = keyboard.nextInt();
            inputUnit = keyboard.next().toUpperCase().charAt(0);
         
            while(!(inputUnit=='C' || inputUnit == 'F')) {
            System.out.print("Enter C to convert to F or vice versa");
            inputUnit = keyboard.next().toUpperCase().charAt(0);
            
            
            
            }// while pit for input validation
            
            if (inputUnit == 'F'){
              output = (double)(inputTemp-32)*5/9;
              System.out.printf("%f%c converted is: %.1fC\n",inputTemp,inputUnit,output);
              
            }
            else {
              output = (double)(inputTemp) *9/5+32;
              System.out.printf("%f%c converted is: %.1fF\n",inputTemp,inputUnit,output);
              
            
            
            
            
            
            }
                
           System.out.println("Do you want to calculate another temp? If so, enter yes");
          
        } while (keyboard.next().equalsIgnoreCase("yes"));
        
            
            
            ////while loop pit.  You want a 'C' OR 'F', if a user enters this
            ////you want to keep them out.  So how do you do the opposite?
            ////How about using !
            ////If a user is in the while pit, tell them want you want to get
            ////them out by entering 'C' OR 'F'.  Grab the char, just like above
            ////before the while pit. 

            //if inputUnit is 'F'  ////remember a primitive type therefore use ==
            ////compute output (F->C).  Assuming you collected an int from the user, you will need
            ////to cast part of the equation as a double or using a double in the equation (ie 5.0).
            ////then nicely format (think printf here) the output to one decimal place.  
            ////%d is for int, %c is for char, %f along with precision for double

            // else
            //  compute output (C->F).  You know at this point the only other possible char is 'C'
            ////You will need to cast part of the equation as a double or use a double (ie 5.0).
            ////then nicely format (think printf here) the output to one decimal place.  
            ////%d is for int, %c is for char, %f along with precision for double
            
            //Now you can will need to collect input for the do-while part
            //Message to user to enter yes to calculate another temp.
       // }while can either use the String collected with equalsIgnoreCase("yes") or force 
        //      toUpperCase/toLowerCase and then grab charAt(0) and have the while evaluate to == 'Y' (or 'y')
    }//// end main ()
}//// end class