package Learning;
import java.util.Scanner;
public class rev {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		int i = sc.nextInt();
		int a = 0 ;
		for(int j = i;j>=1;j--) {
			a+=j;
		}
		System.out.println(a);
	}
}
