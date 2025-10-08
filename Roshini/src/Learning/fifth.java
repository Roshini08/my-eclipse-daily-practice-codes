package Learning;
import java.util.Scanner;
public class fifth {
	public static void main(String[] args) {
		Scanner rose = new Scanner(System.in);
		int marks = rose.nextInt();
		if(marks > 90) {
			System.out.println("pass");
		}
			else if(marks > 70) {
				System.out.println("average");
			}
			else {
				System.out.println("fail");
			}
		}
	}

