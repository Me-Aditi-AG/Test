package Prac1;

import java.util.Scanner;

public class pattern6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc= new Scanner(System.in);
int N= sc.nextInt();

int row=1;
int star=N;

while(row<=N)
{

int i=1;
while(i<=star)
{
if(row==1 || row==N)
{
System.out.print("* ");
}

else
{
if(i==1 || i==N)
{
System.out.print("* ");
}

else
{
System.out.print("  ");
}
}

i++;
}

row++;
System.out.println();

}
	}

}
