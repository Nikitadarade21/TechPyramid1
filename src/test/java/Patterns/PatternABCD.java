package Patterns;

public class PatternABCD {

	public static void main(String[] args) {
		
		char ch='A',n=5;
		for (int i = 0; i < n; i++)
		{
			for (int j = 0; j < n; j++)
			{
			
				System.out.print(ch+ " ");
				ch++;
				
			}
			System.out.println(" ");
		}
		
	}

}
