package Prac1;

import java.util.Scanner;

public class pattern23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner sc= new Scanner(System.in);
int N=sc.nextInt();

int row=1;
int space=0;
int star=2*N+1;
int count=N;

while(row<=2*N+1)
{
int i=1;
while(i<=space)
{
System.out.print("  ");
i++;
}

int j=1;
int val=count;
while(j<=star)
{
System.out.print(val+ " ");
if(j<=star/2)
{
val--;
}
else
{
val++;
}
j++;
}

if(row<=N)
{
star-=2;
space++;
count--;
}
else
{
star+=2;
space--;
count++;
}

System.out.println();
row++;
}

	}

}
