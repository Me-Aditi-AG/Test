package Prac1;

import java.util.Scanner;

public class Pattern20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner sc= new Scanner(System.in);
int N=sc.nextInt();

int row=1;
int ospace=N-1;
int star=1;
int ispace= -1;
int num=1;
while(row<=N)
{
int i=1;
while(i<=ospace)
{
System.out.print("  ");
i++;
}

int j=1;
int val=num;
while(j<=star)
{
System.out.print(val+" ");
val--;
j++;
}

int k=1;
while(k<=ispace)
{
System.out.print("  ");
k++;
}

int m= 1;
int count=1;
if(row==1 || row==N)
{
m=2;
}
while(m<=star)
{
System.out.print(count+ " ");
count++;
m++;

}
if(row<=N/2)
{
ospace-=2;
star++;
ispace+=2;
num++;
}
else
{
ospace+=2;
star--;
ispace-=2;
num--;
}
System.out.println();
row++;

}

	}

}
