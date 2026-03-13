package Prac1;

import java.util.Scanner;

public class oddandevesum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner sc= new Scanner(System.in);
int N=sc.nextInt();

int evensum=0;
int oddsum=0;

int i=1;
while(N>0)
{
int rem= N%10;
N= N/10;

if(i%2==0)
{
evensum= evensum+rem;
}

else
{
oddsum= oddsum+rem;
}
i++;
}

System.out.println("Even sum is " + evensum);
System.out.println("Odd sum is " + oddsum);
	}

}
