package Prac1;

import java.util.Scanner;

public class pattern16 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner sc= new Scanner(System.in);
int N= sc.nextInt();

int row=1;
int star=1;
int space=N-1;

while(row<=N)
{
int i=1;
while(i<=space)
{
System.out.print("  ");
i++;
}

int j=1;
int val=1;
while(j<=star)
{
System.out.print(val+" ");

if(j<=star/2)
{
val++;
}
else
{
val--;
}
j++;
}

System.out.println();
row++;
star+=2;
space--;
}
	}

}
