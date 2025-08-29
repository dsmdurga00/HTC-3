package practics;

import java.util.Scanner;

public class Problem3 {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Find The  Sum of all digit\n");
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Your Number :");
		
		int num = sc.nextInt();
		
		int s = 0;
		
		while(num>0)
		{
			int r = num%10;
			//s = s+r;
			num = num/10;
			s = s+r;
		}
		
		System.out.println("Result :" + s);

	}

}
