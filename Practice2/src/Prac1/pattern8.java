package Prac1;

import java.util.Scanner;

public class pattern8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner sc= new Scanner(System.in);
int N= sc.nextInt();

int row=1;
int star=1;

while(row<=2*N-1)
{

int i=1;
while(i<=star)
{
System.out.print("* ");
i++;
}

if(row<N)
{
star++;
}
else
{
star--;
}
row++;
System.out.println();
}
	}

}
