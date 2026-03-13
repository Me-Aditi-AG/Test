package Prac1;

import java.util.Scanner;

public class LCM {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner sc= new Scanner(System.in);
int dividend = sc.nextInt();
int divisor= sc.nextInt();

int N1= dividend;
int N2= divisor;

while(dividend % divisor !=0)
{
int rem= dividend% divisor;
dividend=divisor;
divisor=rem;

}
int GCD= divisor;

int LCM= (N1*N2)/GCD;
System.out.println(LCM);
	}

}
