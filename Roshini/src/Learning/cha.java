package Learning;
import java.util.Scanner;
public class cha {
	public static void main(String[]args) {
		Scanner rs = new Scanner(System.in);
		System.out.println("enter the first subject mark ");
		int subject1 = rs.nextInt();
		System.out.println("enter the second subject mark ");
		int subject2 = rs.nextInt();
		System.out.println("enter the third subject mark ");
		int subject3 = rs.nextInt();
	if(subject1 > 30 && subject2 > 30 && subject3 > 30) {
		System.out.println("the average is" + (subject1+subject2+subject3)/3);
	}
	

}
}