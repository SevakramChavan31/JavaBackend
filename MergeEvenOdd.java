package com.placement.logical;



public class MergeEvenOdd {
	public static void main(String[] args) {
		
	
	int[] arr1= {1,2,3,4,5};
	int[] arr2= {6,7,8,9};
	
	int[] result=new int[arr1.length + arr2.length];
    int index=0;
    
    for(int i=0; i<arr1.length; i++) {
    	if(arr1[i] % 2 == 0) {
    		result[index++] = arr1[i];
    		
    	}
    }
    for(int i=0;i<arr2.length;i++)
    {
    	if(arr2[i] % 2 != 0)
    	{
    		result[index++]=arr2[i];
    	}
    }
    for(int i=0;i<index;i++) {
    	System.out.print(result[i] +" ");
    }
}
	
}
