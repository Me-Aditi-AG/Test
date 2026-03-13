package Prac1;

import java.util.Scanner;

public class pattern1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
Scanner sc= new Scanner(System.in);
int N =sc.nextInt();

int row=1;
int star=N;

while(row<=N)
{

int i=1;
while(i<=star)
{
System.out.print("* ");
i++;
}

row++;
System.out.println();
}
	}

}
