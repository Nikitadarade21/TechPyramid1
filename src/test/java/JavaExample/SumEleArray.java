package JavaExample;

import java.lang.reflect.Array;

public class SumEleArray {

	public static void main(String[] args) {
		int sum=0;
		int a[]= {10,20,30,40,50};
		for (int i = 1; i < a.length; i++) {
			sum=sum+a[i];
		
		}
		System.out.println("sum of array element is:"+sum);
	}

}
