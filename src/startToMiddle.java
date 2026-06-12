

import java.util.Scanner;

public class startToMiddle {
	
	public static void split(int[] ar)
	{
		for(int i=0;i<ar.length/2;i++)
		{
			System.out.print(ar[i]+" ");
			
		}
	}

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int N=scan.nextInt();
		int[] ar=new int[N];
		
		for(int i=0;i<ar.length;i++)
		{
			ar[i]=scan.nextInt();
		}
		
		split(ar);
	}

}
