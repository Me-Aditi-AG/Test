package Prac1;

import java.util.Scanner;

public class pattern5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner sc= new Scanner(System.in);
int N= sc.nextInt();

int row=1;
int star=N;
int space=-1;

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
if(row==1)
{
k=2;
}
while(k<=star)
{
System.out.print("* ");
k++;
}

row++;
System.out.println();
star--;
space+=2;
}
	}

}
