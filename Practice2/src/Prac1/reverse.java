package Prac1;

import java.util.Scanner;

public class reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner sc= new Scanner(System.in);
int N= sc.nextInt();

while(N>0)
{
int rem=N%10;
System.out.print(rem);
N=N/10;
}

	}

	
	}


