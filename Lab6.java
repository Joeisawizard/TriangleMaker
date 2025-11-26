//Joseph Patterson
import java.util.Scanner;
public class Lab6 {

	public static void main(String[] args) {
		
		Scanner key = new Scanner(System.in);
		
		System.out.println("Enter the height of the triangle: ");
		int height = key.nextInt();
		///declare variable for height
		
		for (int i = 0; i <= height; i++) {
			
			//first for loop determines how many spaces will be needed
			
			for (int x = 0; x <= i; x++) {
				
				System.out.print("*");
				//second for loop adds the actual triangle part (ascending)
			}
			
			System.out.println(" ");
			//this adds a space between each space (shocker)
		} for (int y = height - 1; y >= 0; y--) {
			
			//second for loop does the same thing descending
			
			for (int z = 0; z <= y; z++) {
				
				System.out.print("*");
				//same thing as prior
			}
			System.out.println(" ");
			//adds spaces, again
		}
		
		//exit statement
		System.out.println("End of program!");
		System.exit(0);

	}

}
