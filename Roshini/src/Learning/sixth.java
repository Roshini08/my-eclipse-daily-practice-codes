package Learning;
import java.util.Scanner;
public class sixth {
	public static void main(String[] args) {
		Scanner rose = new Scanner(System.in);
		System.out.println("Enter a number");
		int num = rose.nextInt();
		if( num >= 99 && num <= 999) {
			System.out.println("it is a three digit number");
		}
		else {
			System.out.println("it is  not a three digit number");
		}
		
	}
	

}
