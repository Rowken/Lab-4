import java.util.Scanner;

/**
 * Program Description
 * 1) Takes input
 * 2) Finds Palindrones via for loops
 * @Rowan Cutler
 * @version v1.0
 * @since 10/12/25
 */

public class ReverseWord { 
public static void main (String[] args) {
////vars section
String word, remaining, combined, flipped;
char firstLetter;
Scanner keyboard = new Scanner(System.in);
//do
System.out.print("Enter words to test for palindromes, ensure last word is quit: ");
word = keyboard.next().toLowerCase();
while(!word.equals("quit")){
firstLetter = word.charAt(0);
remaining = word.substring(1);
combined = remaining + firstLetter;
flipped="";
//for loop to flip combined
for (int i= combined.length()-1;i>=0;i--)
flipped += combined.charAt(i);
//test word vs flipped
if (word.equals(flipped))
System.out.println(word + " works.");
else
System.out.println(word + " does not work.");
//get the next word
word = keyboard.next().toLowerCase();
}
}
}

        
        
        
        
        //do{  ////optional do while.  Get main program up and running and then the do while
            
            ////this program allows for adding all words with quit as last word
            ////you can get the first word using .next() and forcing .toLowerCase();
            ////Since we don't know how many words, best to use a while. Create while loop (pit) looking
            ////for the word quit, since we don't want "quit' to work, think ! here
                //on each pass through the while loop, clear combined and flipped 
                //(ie combined = "";)  NOTE-This is 2 "s without a space.
                //get firstLetter
                //get remaining, think substring here
                //set combined to remaining + firstLetter

                //for loop to reverse combined and set to flipped.  Start with right most letter (char)
                //  in combined and add char to flipped, decrement for loop, and stop when no more 
                //  chars left (when you reach 0)
                //  use something like this in the for loop, flipped+=combined.charAt(i);
                //Test to see if flipped is same as word.  HINT-Since strings, must use equals()
                    ////Print out <word> works
                //else
                    ////Print out <word> does not work
                //get next word that while boolean will test (HINT-use same statement just before while loop)
        
////end class