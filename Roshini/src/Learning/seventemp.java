package Learning;
import java.util.Scanner;
public class seventemp {
	public static void main(String[] args) {
		Scanner rs = new Scanner(System.in);
		System.out.println("enter a temperature: ");
		int temp = rs.nextInt();
		if(temp > 30) {
			System.out.println("it is hot");
		}
		else {
			System.out.println("it is cold");
		}
	}
	

}
