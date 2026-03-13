package Prac1;

import java.util.Scanner;

public class fibonnaci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner sc= new Scanner(System.in);
int N=sc.nextInt();

int a=0;
int b=1;

System.out.println(a);
int pos=0;

while(pos<N)
{
System.out.println(b);
pos++;
int c=a+b;
a=b;
b=c;
}
//System.out.println(a);
	}

}
