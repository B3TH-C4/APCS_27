/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		int [] yay = new int[100];
		for(int i = 0; i<yay.length-1; i++){
			yay[i] = (int) (Math.random()*(100-1) + 1);
			
		}

		toStringArray(yay);

		System.out.println("- - - - - - - - - - - - - ");

		System.out.println("Average: " + getArrayAverage(yay));

		System.out.println();

		System.out.println("Minimum: " + getArrayMin(yay));

		System.out.println();

		System.out.println("Maximum: " + getArrayMax(yay));
		

		

		
	}


public static void toStringArray(int [] a){
	int len = a.length;
	for(int c = 0; c < len; c++){
		System.out.println(a[c]);
	}
}
public static int getArrayMax(int [] a){
	int max = 0;
	for(int c = 0; c < a.length; c++){
		if(a[c] > max){
			max = a[c];
		}
	}
	return max;
}
public static int getArrayMin(int [] a){
	int min = Integer.MAX_VALUE;
	for(int c = 0; c < a.length; c++){
		if(a[c] < min){
				min = a[c];
		}
	}
	return min;
}

public static int getArrayAverage(int[]a){
	int count = 0;
	for(int c = 0; c < a.length - 1; c += a[c]){
		count = c;
	}
	return count;

		
}



}
