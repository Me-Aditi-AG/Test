package Prac1;

import java.util.Scanner;

public class primeno {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner sc= new Scanner(System.in);
int N=sc.nextInt();

int i=2;
int fact=0;
while(i<N)
{
if(N%i==0)
{
fact++;
break;
}
i++;
}

if(fact>=1)
{
System.out.println("Not a prime no.");
}
else
{
System.out.println("prime No.");
}
	}

}
