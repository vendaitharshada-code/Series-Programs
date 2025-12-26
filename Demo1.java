package Practice1;

import java.util.Scanner;

public class Demo1 {
	
		public void printnumbers() {
			for(int i=10;i>=0;i--) {
				System.out.println(i);
			}
	}
		
			
		public void Square() {
			for(int i=1;i<=10;i++) {
				int sq=i*i;
				System.out.println(sq);
			}
		}
public void Alphabet() {
	for(char ch ='a';ch<='z';ch++) {
		System.out.print(ch);
		
	}
}
public void Factorial(int n) {
	int fact=1;
	for(int i=1;i<=n;i++) {
		  fact=fact*i;}
		System.out.print(fact);
	}
public void factors(int n) {
	for(int i=1;i<=n;i++) {
		if( n%i==0) {
		System.out.println(i);}}
	
}
public void series() {
	for (int i=1;i<=20;i++) {
		if(i%2==0) {
			System.out.print(i+" ");
		}
	}
	System.out.println();
}
public void series1() {
	for(int i=1;i<=10;i++) {
		if(i%2==0) {
			System.out.print("-"+i+" ");
		}
		else {
			System.out.print(i+" ");
		}
	}
	System.out.println();
}
public void series2() {
	int n=1;
	for(int i=1;i<=4;i++) {
		System.out.print(n+" ");
		n=n*10;
	}
	System.out.println();
}
public void series3() {
	for(int i=1;i<=10;i++) {
		int sq=i*i;
		System.out.print(sq+" ");
	}
	System.out.println();
}

public void primenum() {
	
	for(int i=2;i<=100;i++) {
		boolean isprime=true;
		for(int j=2;j*j<=i;j++) {
		if(i%j==0) {
			isprime=false;
			break;
		}}
		if(isprime) {
			System.out.print(i+" ");
		}}
		System.out.println();
		
	}
public void series4() {
	int sum=0;
	for(int i=1;i<=10;i++) {
		sum+=i;
		System.out.print(sum+" ");		
		
		
	}
	System.out.println();
}
public void series5() {
	int firstterm=0,secondterm=1;
	for(int i=1;i<=10;i++) {
		System.out.print(firstterm+" ");
		int nextterm=firstterm+secondterm;
		firstterm=secondterm;
		secondterm=nextterm;
	}
	System.out.println();
}
public void series6() {
//	int i;
	for( int i=1;i<=5;i++) {
		System.out.print(i+" ");
	}
	for(int  i=4;i>=1;i--) {
		System.out.print(i+" ");
		
	}
	System.out.println();
}
public void series7() {
	int  n=1;
	while(n<=1000) {
		System.out.print(n+" ");
		n=n*10;
	}
	 n=100;
	while( n>=1) {
		System.out.print(n+" ");
		n=n/10;
	}
	System.out.println();
}
public void series8() {
	
	for(int i=1;i<=10;i++) {
		int fact=1;
		for(int j=1;j<=i;j++) {
			 fact=fact*j;}
			System.out.print(i+"!"+"="+fact+",");
		}
		System.out.println();
		
	}
public void series9() {
	int n=10;
	int sumoffactorial=0;
	int currentfactorial=1;
	for(int i=1;i<=n;i++) {
		currentfactorial*=i;
		sumoffactorial+=currentfactorial;}
		
		System.out.print("sumoffactorial till n terms is:"+sumoffactorial);
		}
public void series10() {
	for(int i=1;i<=5;i++) {
		for(int j=1;j<=i;j++) {
		System.out.print(j+" ");
		}
		System.out.println();
	}
}
public void series11() {
	
	for(int i=1;i<=5;i++) {
		for(int j=1;j<=5;j++) {
			System.out.print(i+" ");
		
		}
		System.out.println();
	}
}
public void series12() {
	int n=1;
	for(int i=1;i<=3;i++) {
		for(int j=1;j<=i;j++) {
			System.out.print(n+" ");
			n+=1;
			
		}
		System.out.println();
	}
}
public void series13() {
	for(int i=5;i>=1;i--) {
		for(int j=1;j<=i;j++) {
			System.out.print(i+" ");
		}
		System.out.println();
	}
}
public void series14() {
	for(int i=1;i<=5;i++) {
		for(int j=i;j<=5;j++) {
			System.out.print(" ");
		}
		for(int k=1;k<=(2*i-1);k++) {
			System.out.print("*");
		}
		System.out.println();
		
	}
}
public void series15() {
	int j;
	for(int i=1;i<=3;i++) {
		for( j=1;j<=5;j++) {
			if(i==2) {
				System.out.print("@");
				}
			else {
			
			System.out.print("#");}}
		
		
		System.out.println();}
	}
public void series16() {
	for(int i=1;i<=3;i++) {
		for(int j=1;j<=5;j++) {
			if(i==2&&(j==2||j==3||j==4)) {
				System.out.print("*");
			}
			else {
				System.out.print("#");
			}
		}
		System.out.println();
	}
}
public void series17() {
	
	for(int i=5;i>=1;i--) {
		char ch='A';
		for(int j=1;j<=i;j++) {
			System.out.print(ch+" ");
			ch++;
		}
		System.out.println();
	}
}


	






public static void main(String args[]) {
	Demo1 d=new Demo1();
	d.printnumbers();
	d.Square();
	d.Alphabet();
	d.Factorial(5);
	d.factors(8);
	d.series();
	d.series1();
	d.series2();
	d.series3();
	d.primenum();
	d.series4();
	d.series5();
	d.series6();
	d.series7();
	d.series8();
	d.series9();
	d.series10();
	d.series11();
	d.series12();
	d.series13();
	d.series14();
	d.series15();
	d.series16();
	d.series17();
	
}
}
