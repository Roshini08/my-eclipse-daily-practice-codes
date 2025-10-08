package Learning;
import java.util.Scanner;
public class add {
	public static void main(String[] args) {
		Scanner rs = new Scanner(System.in);
		int n = rs.nextInt();
		if(n>0 && n<4 ) {
			System.out.println("it is a first quarter");
		}
		else if(n>3 && n<7) {
			System.out.println("it is a quarter quarter");
		}
		else if(n>6 && n<10) {
			System.out.println("it is a third quarter");
		}
		else if(n>9 && n<13){
			System.out.println("it is a fourth quarter");
		}
		else {
			System.out.println("Invalid month");
		}
	}

}
