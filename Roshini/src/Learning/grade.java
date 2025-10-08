package Learning;
import java.util.Scanner;
public class grade {
	public static void main(String[] args) {
		Scanner rp =  new Scanner(System.in);
		System.out.println("Enter a marks: ");
		int marks = rp.nextInt();
		if(marks > 90) {
			System.out.println("Grade a");
		}
		else if(marks > 70) {
			System.out.println("Grade b");
		}
		else if (marks > 60) {
			System.out.println("Grade c");
		}
		else if (marks < 50) {
			System.out.println(" this score is below 50 so this is considered as a fail mark");
		}
		}
	}


