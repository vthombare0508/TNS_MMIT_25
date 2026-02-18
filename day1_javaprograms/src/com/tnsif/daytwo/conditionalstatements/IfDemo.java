package com.tnsif.daytwo.conditionalstatements;

public class IfDemo {
	
	public static void main(String[] args)
	{
		int x=10; 
		if(x==5)   // test expression
		{
			System.out.println("Value of x is 5");
		}
		System.out.println(x);
		
		String username="varsh";
		String password ="varsha12";
		if(username == "varsha" || password == "varsha123")
		{
			System.out.println("Login successfully");
		}
	}

}
