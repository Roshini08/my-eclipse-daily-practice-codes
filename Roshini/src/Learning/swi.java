package Learning;
import java.util.Scanner;
public class swi {
	public static void main(String[] args) {
		Scanner rose = new Scanner(System.in);
		int num= rose.nextInt();
		switch(num) {
		case 1:
			System.out.println("one");
			break;
		case 2:
			System.out.println("two");
			break;
		case 3:
			System.out.println("three");
			break;
		case 4:
			System.out.println("four");
			break;
		case 5:
			System.out.println("five");
			break;
		case 6:
			System.out.println("six");
			break;
		case 7:
			System.out.println("seven");
			break;
		default:
			System.out.println("not a number");
		}
	}


}
