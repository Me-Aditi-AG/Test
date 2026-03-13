package Prac1;

import java.util.Scanner;

public class pattern14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner sc= new Scanner(System.in);
int N= sc.nextInt();

int row=1;
int space = N/2;
int star=1;


while(row<=N)
{
int i=1;
while(i<=space)
{
System.out.print("  ");
i++;
}

int j=1;
while(j<=star)
{
if(j==1 || j==star)
{
System.out.print("* ");
}
else
{
System.out.print("  ");
}
j++;
}
if(row<=N/2)
{
space--;
star+=2;
}
else
{
space++;
star-=2;
}
row++;
System.out.println();

}

	}

}
