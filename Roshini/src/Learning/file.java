package Learning;
import java.io.*;
public class file {
	public static void main(String[]args)throws IOException {
		File f =new File("C:\\roshnni\\placement");
		f.mkdir();
		File f1=new File("C:\\roshnni\\placement\\training\\hello");
		f1.mkdirs();
		File f2=new File("C:\\roshnni\\placement\\training\\hello\\students.txt");
		f2.createNewFile();
		FileWriter f3=new FileWriter("C:\\roshnni\\placement\\training\\hello\\student.txt\\");
         f3.write("hi daa");
         f3.flush();
	}
}
