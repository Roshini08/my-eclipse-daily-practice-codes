package Learning;
import java.util.Scanner;

public class control { 
	public static void main(String[] args) {
		Scanner rose = new Scanner(System.in);
		int a = rose.nextInt();
	    if (a<18) {	
	    	System.out.println("  not eligible to vote");
	    }
	    else if(a>60) {
    		System.out.println(" senor vote");
    	}
	    else {
	    	System.out.println(" eligible to vote");
	    	
	    }
	

}
}