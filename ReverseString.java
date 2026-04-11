package com.placement.logical;

import java.util.Scanner;

public class ReverseString 
{
	public static void main(String[] args)
	{
		//Scanner sc=new Scanner(System.in);
		String str="AMBULANCE";       //sc.next();
		String rev = "";
		
		for(int i=str.length()-1;i>=0;i--) 
		{
			rev+=str.charAt(i);
		}
		
		System.out.println("SDtring Reversed : "+rev);

		
	}
	}		
		
		
		
		
//	
//	String str="madam";
//	
//    StringBuilder sb= new StringBuilder(str).reverse();
//    System.out.println(sb);

