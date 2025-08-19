package Patterns;

public class PatternsAEIM {

	public static void main(String[] args) {
		char ch='A',n=4;
		for (int i = 0; i < n; i++)
		{
			//ch='A';
			for (int j = 0; j < n; j++)
			{
				System.out.print(ch);
				ch++;
				//System.out.print("");
				}
			System.out.println("");
		}
//		AEIM
//		BFJN
//		CGKO
//		DHLP
//		
//		for (char row = 'A'; row <= 'D'; row++) {
//            for (int i = 0; i < 4; i++) {
//                char ch = (char)(row + i * 4);
//                System.out.print(ch + " ");
//            }
//            System.out.println();
//        }
//			

	}

}
