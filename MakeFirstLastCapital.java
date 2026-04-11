package com.placement.logical;

public class MakeFirstLastCapital {
 public static void main(String[] args) {
	String str="madam";
	
	//char first=Character.toUpperCase(str.charAt(0));
	//char last=Character.toUpperCase(str.charAt(str.length()-1));
 
//	 char first=Character.toUpperCase(str.charAt(0));
//	 char last=Character.toUpperCase(str.charAt(str.length()-1));
	 
	//String result= first+ str.substring(1,str.length()-1)+last;
	//System.out.print("result "+result);
    str=str.replace(str.charAt(0),Character.toUpperCase(str.charAt(0)));
    str=str.replace(str.charAt(str.length()-1),Character.toUpperCase(str.charAt(str.length()-1)));
    System.out.println(str);
}
 
}
