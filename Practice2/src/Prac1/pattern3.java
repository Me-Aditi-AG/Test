package Prac1;

import java.util.Scanner;

public class pattern3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner sc= new Scanner(System.in);
int N= sc.nextInt();

int row=1;
int star=2*N-1;
int space=0;

while(row<=N)
{
	
	int j=1;
	while(j<=space)
	{
	System.out.print("  ");
	j++;
	}
int i=1;
while(i<=star)
{
System.out.print("* ");
i++;
}


row++;
System.out.println();
star-=2;
space++;
}
	}

}
