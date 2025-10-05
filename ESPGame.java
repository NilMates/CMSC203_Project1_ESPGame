/*
 * Class: CMSC203-22172
 * Instructor: Farnaz Eivazi
 * Description: ESP program that reads inputs from the user and a text file to probabilistically guess a color from a list.
 * 				The results of the game are then written to a text file.
 * Due: 09/15/2025
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment 
 * independently. I have not copied the code from a student or   * any source. I have not given my code to any student.
 * Print your Name here: Nathan Tesfaye
*/

package espGame;

import java.io.File;
import java.util.Scanner;
import java.io.FileReader;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.util.Random;

public class ESPGame {

	public static void main(String[] args) throws IOException {
		//constants
		final String COLOR_FILE = "colors.txt";
		final String OUTPUT_FILE = "ESPResults.txt";
		final int ROUNDS = 3;
		
		
		//variables
		Scanner keyboard = new Scanner(System.in);
		Random random = new Random();
		boolean resumeGame = true;
		
		//initialize game info
		System.out.println("Test your ESP skills!");
		System.out.println("Welcome to extrasensory perception - ESP!");
		
		//while loop menu
		while (resumeGame) {
			System.out.println("Would you please choose one of the 4 options from below:");
			System.out.println("1- Hard: 16 Colors.");
            System.out.println("2- Normal: 10 Colors.");
            System.out.println("3- Easy: 5 Colors.");
            System.out.println("4- End Game.");
            
            System.out.print("Enter the number of your chosen option: ");
            int option = keyboard.nextInt();
            keyboard.nextLine(); //clear buffer
            
            
            if (option == 4) {
            //prompt users info
            	System.out.print("\nEnter name: ");
            	String name = keyboard.nextLine();
            	System.out.print("Describe yourself: ");
            	String description = keyboard.nextLine();
            	System.out.print("Due Date (MM/DD/YY): ");
            	String dueDate = keyboard.nextLine();
            	
            //display user info
            	System.out.println("\nUser Name: " + name);
            	System.out.println("User Info: " + description);
            	System.out.println("Date: " + dueDate);
            	
            //write to file
            	PrintWriter output = new PrintWriter(new FileWriter(OUTPUT_FILE));
            	output.println("Game Over");
            	output.println("Due Date: " + dueDate);
            	output.println("User Name: "+ name);
            	output.println("User Info: "+ description);
            	output.println("Date: "+ dueDate);
            	output.close();
            	
            	System.out.println("\nInformation written to "+ OUTPUT_FILE);
            	break;
            }
            
            int numberOfColors = 0;
            if (option == 1)
            	numberOfColors = 16;
            else if (option == 2)
            	numberOfColors = 10;
            else if (option == 3)
            	numberOfColors = 5;
            else {
            	System.out.println("Invalid entry, please choose from the options provided.");
            	continue;
            }
            
            System.out.print("Enter the filename: ");
            String filename = keyboard.nextLine();
            
            File file = new File(filename);
            Scanner fileReader = new Scanner(file);
            
            System.out.println("There are sixteen colors from a file:");
            int colorCount = 1;
            while (fileReader.hasNextLine() && colorCount <= numberOfColors) {
            	String color = fileReader.nextLine();
            	System.out.println(colorCount + " " + color);
            	colorCount++;
            }
            fileReader.close();
            
            int accuracy = 0;
            
            for (int round = 1; round <= ROUNDS; round++) {
            	System.out.println("\nRound " + round);
            	System.out.println("I am thinking of a color.");
            	System.out.println("Is it one of the colors listed above?");
            	
            	//pick random color
            	int randomNum = random.nextInt(numberOfColors) + 1;
            	
            	//find color in file
            	Scanner findColor = new Scanner(new File(filename));
            	int current = 1;
            	String selectedColor = "";
            	while (findColor.hasNextLine()) {
            		String line = findColor.nextLine().trim();
            		if (current == randomNum) {
            			selectedColor = line;
            			break;
            		}
            		current++;
            	}
            	findColor.close();
            	
            	//prompt user guess
            	System.out.print("Enter your guess: ");
            	String guess = keyboard.nextLine().trim();
            	
            	System.out.println("\nI was thinking of "+ selectedColor + ".");
            	
            	if (guess.equalsIgnoreCase(selectedColor)) {
            		accuracy++;
            	}
            }
            
            System.out.println("Game Over");
            System.out.println("You guessed "+ accuracy+ " out of " + ROUNDS + " colors correctly.");
            
            //prompt continue
            System.out.print("Would you like to continue the game? Yes/No: ");
            String answer = keyboard.nextLine();
            if (!answer.equalsIgnoreCase("Yes")) {
            	resumeGame = false;
            	
            	//prompt user info 
            	System.out.print("\nEnter name: ");
            	String name = keyboard.nextLine();
            	System.out.print("Describe yourself: ");
            	String description = keyboard.nextLine();
            	System.out.print("Due Date (MM/DD/YY): ");
            	String dueDate = keyboard.nextLine();
            	
            	System.out.println("\nUser Name: " + name);
            	System.out.println("User Info: " + description);
            	System.out.println("Date: " + dueDate);
            	
            	PrintWriter output = new PrintWriter(new FileWriter(OUTPUT_FILE));
            	output.println("Game Over");
            	output.println("You guessed "+ accuracy+ " out of " + ROUNDS + " colors correctly.");
            	output.println("Due Date: " + dueDate);
            	output.println("User Name: "+ name);
            	output.println("User Info: "+ description);
            	output.println("Date: "+ dueDate);
            	output.close();
            	
            	System.out.println("\nInformation written to "+ OUTPUT_FILE);
            	break;
            }
		}
		
		keyboard.close();	
		
	}

}
