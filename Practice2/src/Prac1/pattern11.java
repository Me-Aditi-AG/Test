package Prac1;

import java.util.Scanner;

public class pattern11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner sc= new Scanner(System.in);
int N= sc.nextInt();

int row=1;
int space=N-1;
int star=1;
int val=1;
while(row<=N)
{
int i=1;
while(i<=space)
{
System.out.print("\t");
i++;
}

int j=1;
while(j<=star)
{
System.out.print(val+"\t");
j++;
val++;
}

row++;
System.out.println();
star+=2;
space--;
}
	}

}
