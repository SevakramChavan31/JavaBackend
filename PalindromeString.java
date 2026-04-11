  package com.placement.logical;

//import java.util.Scanner;

public class PalindromeString {
	public static void main(String[] args) 
	{
		//Scanner sc=new Scanner(System.in);
		String str= "madam"; //sc.next();
		String rev="";
		
		for(int i=str.length()-1; i>=0; i--)
		{
			
			rev = rev + str.charAt(i);
			
		}
		System.out.println(str.equals(rev)?"Palindrome ":"Not Palindrome");
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		String str="radar";
//		String reversed=new StringBuilder(str).reverse().toString();
//		
//		if(reversed.equals(str)) {
//			System.out.println("String Is  Palindrome ");
//		}
//		else {
//			System.out.println("String Is Not Palindrome ");
//		}
	}

}
