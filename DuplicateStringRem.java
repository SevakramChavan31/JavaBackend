package com.placement.logical;

public class DuplicateStringRem {
	public static void main(String[] args) {
	   String str="Scammerr";
	   String result="";
	   
	   for (int i = 0; i < str.length(); i++) {
           char c = str.charAt(i);
	   
           if(result.indexOf(c)==-1) {
        	   result=result+c;
           }
           //System.out.println(result+"");

	   }
       System.out.println(result+"");

	}
	
}
