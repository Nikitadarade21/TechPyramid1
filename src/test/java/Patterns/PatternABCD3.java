package Patterns;

public class PatternABCD3 {

	public static void main(String[] args) {
		int n=4,num=1;
		char ch ='A';
		for(int i=0;i<n-2;i++)
		{
			
			for(int j=0;j<n;j++)
			{
				System.out.print(ch+" ");	
			}
			
			System.out.println(" ");
			
			for (int j = 0; j <n; j++) {
				System.out.print(num+" ");
			}
			
			System.out.println();
			ch++;
			num++;
			
		}

	}

}
