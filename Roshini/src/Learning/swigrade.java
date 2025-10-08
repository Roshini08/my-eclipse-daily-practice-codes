package Learning;
import java.util.Scanner;
public class swigrade {
	public static void main(String[]args) {
	Scanner rp =new Scanner(System.in);
	char letter = rp.next().charAt(0);
	switch(letter) {
	case 'A':
		System.out.println("excellent");
		break;
	case 'B':
		System.out.println("good");
		break;
	case 'C':
		System.out.println("average");
		break;
	case 'D':
		System.out.println("fail");
		break;
	case 'E':
		System.out.println("poor");
		break;
	 default:
		 System.out.println("not a grade");
	}
	}

}
