package varsham;

import java.util.Scanner;

public class Loop {
	public static void main(String[]args) {
		int s=0;
		Scanner obj=new Scanner(System.in);
		System.out.println("Enter number:");
		int  N=obj.nextInt();
		if (N>=0) {
		for(int i=1;i<=N;i++) {
			s+=i;
		}
		System.out.println("Sum from 1 to "+N+" is:"+s);}
		else if(N<0) {
			System.out.println("Invalid input:N cannot be negative");
		}
		 System.out.print ("~~~~~~~~~~~~~~~~~~~~~\n");
	     System.out.print ("NAME:M.Varsha \n");
	     System.out.print ("REG.NO:2117250020493\n");
	     System.out.print ("~~~~~~~~~~~~~~~~~~~~~\n");
	}

}
