package com.tnsif.daytwo.conditionalstatements;

public class NestedIfDEmo {

	public static void main(String[] args) {

		int a=10, b=5, c=50;
		
		if(a>b)
		{
			if(a>c)
			{
				System.out.println("A is greater number");
			}
			else 
			{
				System.out.println("C is greater number");
			}
			
		}
		if(b>c)
		{
			System.out.println("B is greater number");
		}
		
		
		
	}

}
