package Learning;
import java.util.Scanner;
public class prog {
	public static void main(String[]args) {
		Scanner rose = new Scanner(System.in);
	    String name= rose.nextLine();
		String department =rose.nextLine();
		double score = rose.nextDouble();
		System.out.println("My name is "+name);
		System.out.println("My department is "+department);
		System.out.println("My score is "+score/10);
		
		
		
	}

}
