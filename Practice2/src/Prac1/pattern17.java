package Prac1;

import java.util.Scanner;

public class pattern17 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner sc= new Scanner (System.in);
int N= sc.nextInt();

int row=1;
int num=N;
int star=N;

while(row<=N)
{
int i=1;
int val=N;
while(i<=num)
{
if(i== star)
{
System.out.print("* ");
}

else
{
System.out.print(val+" ");

}
val--;
i++;
}

row++;
System.out.println();
star--;
}

	}
}

