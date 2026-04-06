import java.util.ArrayList;
import java.util.Scanner;
public class Play {
	public static void main(String[] args) {
		System.out.println("Welcome to Mastermind! Become a code Breaker!" +
		"\nYour computer opponent has created a secret code.\nYou have 10 guesses to break it! Create you guess\n" +
		"by choosing any combination of th 4 colors listed\n(repeats are allowed)\n\n" + 
		"Colors: r (red), y (yellow), g (green), a (gray), p (purple), or b (blue)\n" +		//Introduction Message
		"EX: To guess red,red,white,white enter \"rrww\"\n");
		MasterMind game = new MasterMind();
		Scanner console = new Scanner(System.in);					//establishes main objs and
		PrintColor classObj = new PrintColor();						//scanner with feedback str
		String feedback = "";

		while (!game.isExhausted() && !feedback.equals("hhhh")) {
			System.out.print("Make you guess: ");					//While loop that stop when either you run out of turns or
			String input = console.nextLine();						//the user guesses the correct code. The while loop converts
			String[] temp = input.split("");						//the input into an ArrayList then is compared to the code
			ArrayList<String> arr = new ArrayList<>();				//which gives appropiate feedback
			for (int i = 0; i < temp.length; i++) {
				arr.add(temp[i]);
			}
			String color = classObj.printColor(arr);
			feedback = game.hitOrMiss(arr);									//gvies the user visual of their guess and
			System.out.println("\n" + color + "Feedback: " + feedback);		//decrements a turn
			game.loseTurn();
		}
		if (feedback.equals("hhhh")) {
			System.out.println("\nYou won after only " + (10 - game.getTurns()) + " guesse(s)!");}		//logic whether user wins or loses
		else {																							//giving respective messages
			System.out.println("\nSorry you were unable to guess the right code");}
		System.out.println("The answer was: " + classObj.printColor(game.getPegs()));			//shows answer with colors
	}
}		//if the message were reduced to one line the class could have been under 31 lines