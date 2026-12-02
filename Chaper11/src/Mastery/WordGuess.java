package Mastery;
import java.io.*;
import java.util.*;
public class WordGuess 
{

	public static void main(String[] args) 
	{
		final String FLAG = "!";

		//Create a File object with the name of your file is the parameter
		File secretFile;
		String Response;
		Scanner input = new Scanner(System.in);
		//Declare a File reader object
		secretFile = new File("C:\\Users\\49139005\\git\\CS30P1\\Chaper11\\src\\Mastery\\Secret.txt");
		//Declare a BufferedReader object
		BufferedReader readFile;
		//Create a random number object
		Random rand = new Random();
		int randomInt = rand.nextInt(100);
		
		int numWords, wordToGuess;
		String secretWord = "";
		String wordSoFar = "", updatedWord = "";
		String letterGuess, wordGuess = "";
		int numGuesses = 0;	
		
		

		/* select secret word */
		try {
				//initialize the file reader object to name of the file object
               FileInputStream in = new FileInputStream(secretFile);
               ObjectInputStream ReadsecretFile = new ObjectInputStream(in);
               //initialize the BufferedReader object to the name of the file reader as a parameter
               FileReader fileReader = new FileReader("Secret.txt"); //
               BufferedReader bufferedReader = new BufferedReader(fileReader); //
				//Get the number of words in the file using readFile
               
               //update the word to guess to the random object and number of words read plus one
              
				
               //iterate through the word to guess slots
                       //update the secret work from the lines read from the file
              
               //close your BufferedReader object
               //close your FileReader object
				
   	} 
	catch (FileNotFoundException e) 
		{
			System.out.println("File could not be found.");
			System.err.println("FileNotFoundException: " + e.getMessage()); 
		}
	catch (IOException e) 
		{
			System.out.println("Problem with input/output.");
			System.err.println("IOException: " + e.getMessage());
		}



		/* begin the game */
		System.out.println("WordGuess game.\n");

       //iterate through the secret word, and update the word so far variable to represent using dashes 
       //the length of the secret word
       //output the word so far using dashes
	



		/* allow player to make guesses*/

		do {
			//?? prompt for a letter


			/* increment number of guesses */
			//?

			/* player correctly guessed a letter--extract string in wordSoFar up to the letter
			 * guessed and then append guessed letter to that string. Next, extract rest of
			 * wordSoFar and append after the guessed letter
			 */
			
            //???





			/* display guessed letter instead of dash */
			    //??


		} while (!letterGuess.equals(FLAG) && !wordSoFar.equals(secretWord));



       
		/* finish game and display message and number of guesses */
		
       //??
	}
}