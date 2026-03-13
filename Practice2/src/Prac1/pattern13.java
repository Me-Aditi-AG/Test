package Prac1;

import java.util.Scanner;

public class pattern13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner sc= new Scanner (System.in);
int N=sc.nextInt();

int row=1;
int star= N/2;
int space=1;

while(row<=N)
{

int i=1;
while(i<=star)
{

System.out.print("* ");

i++;
}

int j=1;
while(j<=space)
{
System.out.print("  ");
j++;
}

int k=1;

while(k<=star)
{
System.out.print("* ");
k++;
}

if(row<=N/2)
{
star--;
space+=2;
}

else
{
star++;
space-=2;
}

row++;
System.out.println();
}
	}

}
