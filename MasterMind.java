import java.util.ArrayList;

public class MasterMind extends ComparePegs {
	private int turns;
	public MasterMind() {				//Creates an object that extends on ComparePegs
		turns = 10;						//to add turns included in MasterMind
	}
	public boolean isExhausted() {
		if (turns < 1) {				//used for wanting to know if the player is out
			return true;				//out of turns
		}
		return false;
	}
	public void loseTurn() {
		turns--;						//decrements one turn from object
	}
	public int getTurns() {				//used to get number of guesses by user
		return turns;
	}
	public String hitOrMiss(ArrayList<String> input) {
		String result = "";
		ArrayList<String> copy = new ArrayList<>(this.getPegs());
		for (int i = 0; i < input.size(); i++) {
			if (input.get(i).equals(copy.get(i))) {
				result += "h";
				input.remove(i);						//Determines wether or not what the user inputed
				copy.remove(i);							//hit or missed and returns the string of 
				i--;									//feedback
			}
		}
		for (int i = 0; i < input.size(); i++) {
			if (copy.contains(input.get(i))) {			//The reason this class extended 30 lines
				result += "m";							//is due to majority of the games key functions
				copy.remove(input.get(i));				//and most complicated function being put
				input.remove(i);						// together into one class
				i--;
			}
		}
		return result;
	}
}