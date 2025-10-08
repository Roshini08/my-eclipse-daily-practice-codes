package Learning;
import java.util.Scanner;
public class third {
	public static void main(String[] args) {
		Scanner rose=new Scanner(System.in);
		int n = rose.nextInt();
		if(n%4 == 0 && n%400 == 0 && n%100 != 0) {
			System.out.println("it is a leap year");
		}
		else {
			System.out.println("it is a not leap year");}
			
		}
	}


