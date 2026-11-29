package java8;
import java.util.Scanner;
public class Prvi {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		System.out.print("Unesite prirodan broj N: ");
		int n = sc.nextInt();
		
		String binarni = " ";
		while(n>0) {
			binarni = (n % 2) + binarni;
			n = n/2;
		}
		
		/* Za oktalni
		String oktalni = " ";
		while(n>0) {
			oktalni = (n % 8) + oktalni;
			n = n/8;
		}*/
		
		System.out.println("Binarno: " + binarni);
		sc.close();
	}

}
