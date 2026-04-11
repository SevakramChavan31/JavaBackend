package com.placement.logical;

public class Anagram {
	public static void main(String[] args) {
		String s1="dusty";
		String s2="study";
		
		char[] a=s1.toCharArray();
		char[] b=s2.toCharArray();
		int c=0;
	
		if(a.length==b.length) 
		{		
			for(int i=0;i<a.length;i++)
			{
				for(int j=0;j<a.length;j++)
				{
					if(a[i]==b[j])c++;
				}
			}
			
			if(c==a.length)System.out.println("Anagram");//?"Anagram":"not anagram";
			else System.out.println(" Not Anagram");
		}
		else
		{
			System.out.println(" Not Anagram");
		}
	}
}	
			
//			String x= "listen";
//			String y="silent";
//			
//			char[] a=x.toCharArray();
//			char[] b=y.toCharArray();			
//			int c=0;
//			 for( int i=0;i<a.length;i++) {
//				 for(int j=0;j<b.length;j++) {
//					 if(a[i]==b[j])
//						 c++;
//				 }
//			 }
//			 System.out.print(false);
//			
//		   
//			
			
			
			
			
			
			
			
			
			
			
			
		
				
		//Arrays.sort(a);
		//Arrays.sort(b);
		
	//System.out.println(Arrays.equals(a, b)?"Anagram ":" not Anagram");
	
 
	

