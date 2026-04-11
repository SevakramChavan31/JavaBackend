package com.placement.logical;

public class LenghtOfString {
	
		public static void main(String[] args)
		{
			String s= "Sevakram Chavan";

			int c=0;
			for(char ch : s.toCharArray())
			{
				c++;
			}
			
			System.out.println("The Length of string  is : "+c);
		}
	}
