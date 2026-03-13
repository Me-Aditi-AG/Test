package Prac1;

import java.util.Scanner;

public class pattern18 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner sc= new Scanner(System.in);
int N=sc.nextInt();

int row=1;
int num=1;
int val=1;

while(row<=2*N-1)
{

int i=1;
while(i<=num)
{
if(i%2==0)
{
System.out.print("* ");
}
else
{
System.out.print(val+" ");
}
i++;
}

if(row<=N-1)
{
num+=2;
val++;
}

else
{
num-=2;
val--;
}

System.out.println();
row++;
}
	}

}
