package Patterns;

public class PatternABCD1234 {

	public static void main(String[] args) {
		char ch ='A'; int n=2,num=1;
		for (int i = 0; i < n; i++) {
			ch='A';
			num=1;
			for (int j = 0; j < n; j++) {
				
				System.out.print(ch+" ");
				System.out.print(num+" ");
				ch++;
				num++;
			}
			System.out.println();
			ch='A';
			num=1;
			for (int j = 0; j < n; j++) {
				
				System.out.print(ch+" ");
				System.out.print(num+" ");
				ch++;
				num++;
			}
			System.out.println("");
		}

	}

}
