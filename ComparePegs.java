import java.util.ArrayList;
public class ComparePegs {
	private ArrayList<String> pegs;					//creates an object that stores 
													//pegs as a feild
	public ComparePegs() {
		pegs = generatePegs();
	}
	public ArrayList<String> generatePegs() {
		ArrayList<String> result = new ArrayList<>();			//generates a random code using
		String[] convert = {"r", "g", "y", "b", "p", "a"};		//using an array to convert the ints
		for (int i = 0; i < 4; i++) {							//to strings
			result.add(convert[(int)(Math.random() * 6)]);
		}
		return result;
	}
	public ArrayList<String> getPegs() {
		return pegs;
	}
	public void printPegs() {
		for (int i = 0; i < pegs.size(); i++) {		//prints pegs for testing
			System.out.print(pegs.get(i));
		}
		System.out.println();
	}
}	 