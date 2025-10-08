package Learning;
import java.util.Scanner;
public class in {
	public static void main(String[]args) {
		Scanner rose = new Scanner(System.in);
	String name = rose.nextLine();
	int age = rose.nextInt();
	rose.nextLine();
	String add = rose.nextLine();
	System.out.println("my name is " +name);
	System.out.println("age is " +age);
	System.out.println("address "+add);
	}

}
