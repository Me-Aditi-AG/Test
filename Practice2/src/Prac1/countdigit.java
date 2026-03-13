package Prac1;

import java.util.Scanner;

public class countdigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner sc= new Scanner(System.in);
int N=sc.nextInt();
int digit= sc.nextInt();

int pos=0;
while(N>0)
{
int rem=N%10;
if(rem==digit)
{
pos++;
}
N=N/10;
}

System.out.println("Digit occurs in given number = " + pos + "times");
	}

}
