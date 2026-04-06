import java.util.ArrayList;
public class PrintColor {
	public static final String ANSI_RESET = "\u001B[0m";
	public static final String ANSI_RED = "\u001B[31m";       //variables used to make colors
	public static final String ANSI_GREEN = "\u001B[32m";
	public static final String ANSI_YELLOW = "\u001B[33m";
	public static final String ANSI_BLUE = "\u001B[34m";
	public static final String ANSI_PURPLE = "\u001B[35m";
	public static final String ANSI_GRAY = "\u001B[37m";
	
	public String printColor(ArrayList<String> input) {		//converts the single letters into 
		String row = "";									//colors and returns the string
		for (int i = 0; i < input.size(); i++) {
			String temp = input.get(i);
			if (temp.equals("r")) {
				row += ANSI_RED + "\u25A0" + ANSI_RESET;}
			else if (temp.equals("y")) {
				row += ANSI_YELLOW + "\u25A0" + ANSI_RESET;}
			else if (temp.equals("g")) {
				row += ANSI_GREEN + "\u25A0" + ANSI_RESET;}
			else if (temp.equals("a")) {
				row += ANSI_GRAY + "\u25A0" + ANSI_RESET;}
			else if (temp.equals("p")) {
				row += ANSI_PURPLE + "\u25A0" + ANSI_RESET;}
			else if (temp.equals("b")) {
				row += ANSI_BLUE + "\u25A0" + ANSI_RESET;}
		}
		return row;}
}