import java.util.Scanner;
import java.util.ArrayList;

public class tester {
	public static void main(String args[]) {
		Scanner console = new Scanner(System.in);

		MasterMind test = new MasterMind();
		test.printPegs();

		String input = console.nextLine();
		String[] com = input.split("");								//tester class to test multiple different
		ArrayList<String> comparator = new ArrayList<>();			//function of classes
		for (int i = 0; i < com.length; i++) {
			comparator.add(com[i]);
		}
		System.out.println(comparator);
		System.out.println(test.hitOrMiss(comparator));
		PrintColor classObj = new PrintColor();
		System.out.println(classObj.printColor(test.getPegs()));
	}
}